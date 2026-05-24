package com.exambridge;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class ExamServer {
    private static final int PORT = 8888;
    private static final Map<String, Integer> systemGradebook = new ConcurrentHashMap<>();
    private static final Map<String, String> studentCredentials = new HashMap<>();
    private static List<Question> masterQuestions = new ArrayList<>();

    static {
        // Simple seed database for mock registration check
        studentCredentials.put("Erika Jazly Godoy", "secure123");
        studentCredentials.put("Admin Student", "password2026");
    }

    public static void main(String[] args) {
        ExamService service = new ExamService();
        service.seedInitialQuestionsIfMissing();
        masterQuestions = service.loadQuestions();

        System.out.println("==========================================");
        System.out.println("  EXAMBRIDGE SECURE TESTING ENGINE LIVE   ");
        System.out.println("==========================================");
        System.out.println("[SERVER] Listening across communication node port: " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("[CONNECTION] Client logged on via interface IP: " + clientSocket.getInetAddress());
                new Thread(new StudentClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Fatal execution crash on central server: " + e.getMessage());
        }
    }

    private static class StudentClientHandler implements Runnable {
        private final Socket socket;
        private String studentUsername = "Unknown Account";

        public StudentClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (ObjectOutputStream networkOut = new ObjectOutputStream(socket.getOutputStream());
                 ObjectInputStream networkIn = new ObjectInputStream(socket.getInputStream())) {

                // Authentication Protocol Block
                networkOut.writeUTF("AUTH_PROMPT|Please submit your full Student Registration Name:");
                networkOut.flush();
                String usernameInput = networkIn.readUTF().trim();

                networkOut.writeUTF("PASS_PROMPT|Please submit your Security Access Password:");
                networkOut.flush();
                String passwordInput = networkIn.readUTF().trim();

                if (!studentCredentials.containsKey(usernameInput) || !studentCredentials.get(usernameInput).equals(passwordInput)) {
                    networkOut.writeUTF("REJECT|Authentication mismatch. Connection terminated.");
                    networkOut.flush();
                    return;
                }

                this.studentUsername = usernameInput;
                System.out.println("[ACTIVE SESSION] ID: " + studentUsername + " authorized successfully.");
                networkOut.writeUTF("START_CONFIRM|Credentials valid. Preparing examination terminal streaming lines...");
                
                networkOut.writeInt(masterQuestions.size());
                networkOut.flush();

                int calculatedPoints = 0;
                int maxPossiblePoints = 0;
                int timeLimitSeconds = 60; // 60 seconds allocation per question item

                for (Question question : masterQuestions) {
                    maxPossiblePoints += question.getPoints();
                    networkOut.writeObject(question);
                    networkOut.writeInt(timeLimitSeconds);
                    networkOut.flush();

                    // Network read with explicit timeout constraints
                    socket.setSoTimeout(timeLimitSeconds * 1000); 
                    
                    try {
                        String inputResponse = networkIn.readUTF();
                        if (question.validateAnswer(inputResponse)) {
                            calculatedPoints += question.getPoints();
                        }
                    } catch (SocketTimeoutException e) {
                        System.out.println("[TIMEOUT EXPIRED] Student " + studentUsername + " ran out of time on an item.");
                        networkOut.writeUTF("TIME_EXPIRED_NOTICE|Time expired for that question block!");
                        networkOut.flush();
                        // Reset timeout to let loop continue processing gracefully
                        socket.setSoTimeout(0);
                        continue;
                    }
                    socket.setSoTimeout(0);
                }

                systemGradebook.put(studentUsername, calculatedPoints);
                networkOut.writeUTF("SCORE_REPORT|Evaluation complete. Score metric received: " 
                        + calculatedPoints + " / " + maxPossiblePoints + " total points.");
                networkOut.flush();

                System.out.println("[FINALIZE COMPLETED] Student: " + studentUsername + " logged grade: " + calculatedPoints);

            } catch (Exception e) {
                System.err.println("[SESSION INTERRUPT] Connection dropped for user: " + studentUsername);
            } finally {
                try {
                    socket.close();
                } catch (IOException ex) {
                    System.err.println("Error cleaning local pipeline resources: " + ex.getMessage());
                }
            }
        }
    }
}