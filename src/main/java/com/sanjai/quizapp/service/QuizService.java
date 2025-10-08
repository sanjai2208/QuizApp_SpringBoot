package com.sanjai.quizapp.service;

import com.sanjai.quizapp.model.Question;
import com.sanjai.quizapp.model.QuestionWrapper;
import com.sanjai.quizapp.model.Quiz;
import com.sanjai.quizapp.model.Response;
import com.sanjai.quizapp.repository.QuestionRepo;
import com.sanjai.quizapp.repository.QuizRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private QuizRepo quizRepo;
    private QuestionRepo questionRepo;

    public QuizService(QuizRepo quizRepo, QuestionRepo questionRepo) {
        this.quizRepo = quizRepo;
        this.questionRepo = questionRepo;
    }

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);

        quizRepo.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }



    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int quizId) {
       Optional<Quiz> quiz = quizRepo.findById(quizId);
       List<Question> questionsFromDB = quiz.get().getQuestions();
       List<QuestionWrapper> questionForUser = new ArrayList<>();
        for(Question q : questionsFromDB){
            QuestionWrapper qw = new QuestionWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4());
            questionForUser.add(qw);
        }

       return new ResponseEntity<>(questionForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(
            Integer id, List<Response> responses) {
        Quiz quiz = quizRepo.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int rightAns = 0;
        int i = 0;
        for(Response response : responses){
                if(response
                        .getResponse()
                        .equals(questions
                                .get(i)
                                .getCorrectAnswer()))
                {
                    rightAns++;
                }
                i++;
        }
        return new ResponseEntity<>(rightAns, HttpStatus.OK);
    }
}
