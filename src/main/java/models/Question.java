package models;
import java.time.LocalDateTime;

public class Question {
    
    private int questionID;
    private String questionTopic;
    private String question;
    private int correctAnswerIndex;
    private String feedback;

    private boolean answered;
    private int attempts;
    private int correctAttempts;
    private String lastAnswered;


    public Question(int givenQuestionID, String givenQuestionTopic, 
        String givenQuestion, int givenCorrectAnswerIndex, 
        String givenFeedback, boolean givenAnswered, 
        int givenAttempts, int givenCorrectAttempts,
        String givenLastAnswered) {
        questionID = givenQuestionID;
        questionTopic = givenQuestionTopic;
        question = givenQuestion;
        correctAnswerIndex = givenCorrectAnswerIndex;
        feedback = givenFeedback;
        answered = givenAnswered;
        attempts = givenAttempts;
        correctAttempts = givenCorrectAttempts;
        lastAnswered = givenLastAnswered;
    
    }

    public int getQuestionID() {
        return questionID;
    }
    public void setQuestionID(int givenQuestionID) {
        questionID = givenQuestionID;
    }

    public String getQuestionTopic() {
        return questionTopic;
    }
    public void setQuestionTopic(String givenQuestionTopic) {
        questionTopic = givenQuestionTopic;
    }

    public String getQuestion() {
        return question;
    }
    public void setQuestion(String givenQuestion) {
        question = givenQuestion;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }
    public void setCorrectAnswerIndex(int givenCorrectAnswerIndex) {
        correctAnswerIndex = givenCorrectAnswerIndex;
    }

    public String getFeedback() {
        return feedback;
    }
    public void setFeedback(String givenFeedback) {
        feedback = givenFeedback;
    }

    public boolean getAnswered() {
        return answered;
    }
    public void setAnswered(boolean givenAnswered) {
        answered = givenAnswered;
    }

    public int getAttempts() {
        return attempts;
    }
    public void setAttempts(int givenAttempts) {
        attempts = givenAttempts;
    }

    public int getCorrectAttempts() {
        return correctAttempts;
    }
    public void setCorrectAttempts(int givenCorrectAttempts) {
        correctAttempts = givenCorrectAttempts;
    }

    public String getLastAnswered() {
        return lastAnswered;
    }
    public void setLastAnswered(String givenLastAnswered) {
        lastAnswered = givenLastAnswered;
    }
}
