package com.quizapp.desktop.engine;

import com.quizapp.desktop.model.Question;
import com.quizapp.desktop.repository.QuestionBank;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizEngine {
    private final List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private int streak = 0;

    public QuizEngine() {
        this.questions = new ArrayList<>(QuestionBank.getStandardQuestions());
        Collections.shuffle(this.questions);
    }

    public Question getCurrentQuestion() {
        if (currentIndex < questions.size()) {
            return questions.get(currentIndex);
        }
        return null;
    }

    public boolean submitAnswer(int optionIndex) {
        Question current = getCurrentQuestion();
        if (current == null) return false;

        boolean isCorrect = (current.getCorrectIndex() == optionIndex);
        if (isCorrect) {
            streak++;
            int multiplier = Math.min(3, 1 + (streak / 2));
            score += (100 * multiplier);
        } else {
            streak = 0;
        }
        return isCorrect;
    }

    public void advance() {
        currentIndex++;
    }

    public void reset() {
        currentIndex = 0;
        score = 0;
        streak = 0;
        Collections.shuffle(questions);
    }

    public int getCurrentIndex() { return currentIndex; }
    public int getScore() { return score; }
    public int getStreak() { return streak; }
    public int getTotalQuestions() { return questions.size(); }
}