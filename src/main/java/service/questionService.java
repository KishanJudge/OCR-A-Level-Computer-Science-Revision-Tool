package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import models.Question;
import models.returnMessage;
import models.Answer;
import repositories.questionRepository;
import repositories.userRepository;

public class questionService {
    
    private questionRepository questionRepo = new questionRepository();

    public Question getRandomQuestion() {

        try {
            Question fetchedQuestion = questionRepo.getRandomQuestion();
            return fetchedQuestion;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println(e.getMessage());
            return null;          
        }
    }

    //need to do error handling wi returnMessage
    //returns a list with the question list as the first ekement, and the return message as the second.
    public List<Object> fetchQuestionsFromTopic(String givenTopic) {

        List<Object> returnMult = new ArrayList<>();
        
        try {
            returnMult.add(questionRepo.getQuestionsFromTopic(givenTopic));
            returnMult.add(new returnMessage("Questions successfully fetched", true));
            return returnMult;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println(e.getMessage());
            return null;
        }
    }

    public List<Answer> getAnswers(int givenQuestionID) {
        
        try {
            List<Answer> fetchedAnswers = questionRepo.getAnswers(givenQuestionID);
            return fetchedAnswers;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println(e.getMessage());
            return null;
        }
    }

    public List<Question> fetchUnansweredQuestions(List<Question> questions) {
    
        //iterate through the questions and check if they are unanswered
        //if they are, add them to a new list of questions. 
        //return that list

        List<Question> filteredQuestions = new ArrayList<>();

        for (Question q : questions) {
            if (q.getAnswered() == true) {
                filteredQuestions.add(q);
            }
        }

        return filteredQuestions;
    }

    

    public void fetchIncorrectQuestionsByOrder(List<Question> questions) {

        //return questions by order of % incorrect attempts
        
        List<Question> filteredQuestions = new ArrayList<>();
        float percentage;

        for (Question q : questions) {
            //find the percentage of incorrect attempts on the question
            //knowing the maximum number of questions in the bank is around 1 thousand
            //I will be using merge sort because insertion sort avg / worst is O(n^2) which is too high
            //

            percentage = (float) ((q.getAttempts() - q.getCorrectAttempts()) / q.getAttempts() * 100);


        }
    
    }
}
