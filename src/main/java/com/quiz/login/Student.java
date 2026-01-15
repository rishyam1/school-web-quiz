package com.quiz.login;

import java.util.HashMap;
import java.util.Map;

public class Student {

    private String name;
    private String email;

    // Track progress by category: "mathematics" -> number of questions answered
    private Map<String, Integer> progress;

    // Track answers by category: "mathematics" -> list of selected answers
    private Map<String, String[]> answers;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.progress = new HashMap<>();
        this.answers = new HashMap<>();
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Map<String, Integer> getProgress() { return progress; }
    public Map<String, String[]> getAnswers() { return answers; }

    // Update progress
    public void setProgress(String category, int completed) {
        progress.put(category, completed);
    }

    // Save answers for a category
    public void setAnswers(String category, String[] answers) {
        this.answers.put(category, answers);
    }
}
