package com.quizapp.desktop.model;

public class Question {
    private final String id;
    private final String title;
    private final String questionText;
    private final String codeSnippet;
    private final String[] options;
    private final int correctIndex;
    private final String explanation;

    public Question(String id, String title, String questionText, String codeSnippet, 
                    String[] options, int correctIndex, String explanation) {
        this.id = id;
        this.title = title;
        this.questionText = questionText;
        this.codeSnippet = codeSnippet;
        this.options = options;
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getQuestionText() { return questionText; }
    public String getCodeSnippet() { return codeSnippet; }
    public String[] getOptions() { return options; }
    public int getCorrectIndex() { return correctIndex; }
    public String getExplanation() { return explanation; }
}