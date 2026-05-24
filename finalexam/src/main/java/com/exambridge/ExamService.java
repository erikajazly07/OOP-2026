package com.exambridge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExamService {
    private static final String FILE_PATH = "questions.json";
    private final Gson gson;

    public ExamService() {
        // preserve underlying subclass information in raw text JSON
        RuntimeTypeAdapterFactory<Question> adapterFactory = RuntimeTypeAdapterFactory
                .of(Question.class, "type")
                .registerSubclass(MultipleChoiceQuestion.class, "MultipleChoice")
                .registerSubclass(TrueFalseQuestion.class, "TrueFalse");

        this.gson = new GsonBuilder()
                .registerTypeAdapterFactory(adapterFactory)
                .setPrettyPrinting()
                .create();
    }

    public void seedInitialQuestionsIfMissing() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            List<Question> defaultBank = new ArrayList<>();
            defaultBank.add(new MultipleChoiceQuestion(
                    "Which OOP principle is achieved by hiding data behind private accessors?", 
                    5, 
                    Arrays.asList("Polymorphism", "Encapsulation", "Inheritance", "Abstraction"), 
                    'B'));
            defaultBank.add(new TrueFalseQuestion(
                    "Java ServerSockets can handle multiple clients without spawning separate threads.", 
                    3, 
                    false));
            defaultBank.add(new MultipleChoiceQuestion(
                    "What is the time complexity of looking up a record inside a HashMap by key?", 
                    5, 
                    Arrays.asList("O(N)", "O(log N)", "O(1)", "O(N log N)"), 
                    'C'));

            saveQuestions(defaultBank);
            System.out.println("[SYSTEM INFO] Generated brand new sample question bank file.");
        }
    }

    public void saveQuestions(List<Question> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            gson.toJson(list, List.class, writer);
        } catch (IOException e) {
            System.err.println("CRITICAL: Failed saving question state schema! " + e.getMessage());
        }
    }

    public List<Question> loadQuestions() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            Question[] array = gson.fromJson(reader, Question[].class);
            return new ArrayList<>(Arrays.asList(array));
        } catch (IOException e) {
            System.err.println("Error pulling question sets. Delivering fallback cache.");
            return new ArrayList<>();
        }
    }
}