package com.exambridge;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ExamClient {
    private static final String HOST = "localhost";
    private static final int PORT = 8888;

    // A volatile flag to communicate between the main input thread and the ticking clock thread
    private static volatile boolean inputSubmitted = false;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   EXAMBRIDGE STUDENT TERMINAL NODE  ");
        System.out.println("==========================================");

        try (Socket socket = new Socket(HOST, PORT);
             ObjectInputStream networkIn = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream networkOut = new ObjectOutputStream(socket.getOutputStream());
             Scanner userConsole = new Scanner(System.in)) {

            // Handshake User Verification Sequence
            String namePrompt = networkIn.readUTF();
            System.out.println("\n" + namePrompt.split("\\|")[1]);
            System.out.print("User Name > ");
            String name = userConsole.nextLine();
            networkOut.writeUTF(name);
            networkOut.flush();

            String passPrompt = networkIn.readUTF();
            System.out.println("\n" + passPrompt.split("\\|")[1]);
            System.out.print("Password  > ");
            String password = userConsole.nextLine();
            networkOut.writeUTF(password);
            networkOut.flush();

            String serverStatusMessage = networkIn.readUTF();
            System.out.println("\n[SERVER STATUS]: " + serverStatusMessage.split("\\|")[1]);

            if (serverStatusMessage.startsWith("REJECT")) {
                return;
            }

            int totalItems = networkIn.readInt();
            System.out.println("Exam consists of " + totalItems + " consecutive items.");

            for (int i = 0; i < totalItems; i++) {
                try {
                    Object receivedObj = networkIn.readObject();
                    if (receivedObj instanceof String && ((String) receivedObj).startsWith("SCORE_REPORT")) {
                        printScoreReport((String) receivedObj);
                        return;
                    }

                    Question question = (Question) receivedObj;
                    int countdownTime = networkIn.readInt();

                    System.out.println("\n------------------------------------------");
                    System.out.println("Item #" + (i + 1) + " of " + totalItems);
                    System.out.println(question.getDisplayString());
                    System.out.println("------------------------------------------");

                    // Reset input status tracking state
                    inputSubmitted = false;
                    
                    // Fire up the interactive runtime countdown display
                    Thread liveClock = startLiveTickingTimer(countdownTime);

                    // Grab user console input character-by-character or via fallback reader
                    String answer = "";
                    long startTime = System.currentTimeMillis();
                    long maxDurationMs = countdownTime * 1000L;

                    // Non-blocking stream evaluator loop
                    BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
                    while ((System.currentTimeMillis() - startTime) < maxDurationMs) {
                        if (consoleReader.ready()) {
                            answer = consoleReader.readLine();
                            inputSubmitted = true;
                            break;
                        }
                        Thread.sleep(50); // Small poll interval to keep CPU usage low
                    }

                    liveClock.interrupt();
                    System.out.print("\n"); // Reset terminal pointer cleanly downstream

                    // If they timed out before hitting enter, let the network know
                    if (!inputSubmitted) {
                        answer = "TIMEOUT";
                    }

                    networkOut.writeUTF(answer);
                    networkOut.flush();

                } catch (OptionalDataException ode) {
                    String textAlert = networkIn.readUTF();
                    if (textAlert.startsWith("SCORE_REPORT")) {
                        printScoreReport(textAlert);
                        return;
                    } else {
                        System.out.println("\n" + textAlert.split("\\|")[1]);
                    }
                }
            }

            // Fallback collector for final scorecard delivery
            String finalReport = networkIn.readUTF();
            printScoreReport(finalReport);

        } catch (Exception e) {
            System.out.println("\n[CRITICAL ALERT] Session concluded or interrupted by network timeout configuration rules.");
        }
    }

    private static void printScoreReport(String rawReport) {
        System.out.println("\n==========================================");
        System.out.println("         OFFICIAL EXAMINATION RESULT       ");
        System.out.println("==========================================");
        System.out.println(rawReport.split("\\|")[1]);
        System.out.println("==========================================");
    }

    private static Thread startLiveTickingTimer(final int limitSeconds) {
        Thread timerThread = new Thread(() -> {
            try {
                for (int t = limitSeconds; t >= 0; t--) {
                    if (Thread.currentThread().isInterrupted() || inputSubmitted) return;

                    // Using \r carriage return to wipe and refresh the active timer line dynamically
                    if (t <= 10) {
                        // Flashes a warning indicator if remaining allocation dips below 10 seconds
                        System.out.print("\r⏳ TIME REMAINING: [" + t + "s] ⚠️ HURRY! Enter choice > ");
                    } else {
                        System.out.print("\r⏳ TIME REMAINING: [" + t + "s] -> Enter choice > ");
                    }
                    System.out.flush();
                    
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ignored) {}
        });
        timerThread.setDaemon(true);
        timerThread.start();
        return timerThread;
    }
}