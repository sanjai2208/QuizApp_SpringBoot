package com.sanjai.quizapp.service;

import com.sanjai.quizapp.Question;
import com.sanjai.quizapp.repository.QuestionRepo;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    private QuestionRepo questionRepo;

    public QuestionService(QuestionRepo questionRepo) {
        this.questionRepo = questionRepo;
    }

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }


    public List<Question> getQuestionByCategory(String category) {
        return questionRepo.findAllByCategory(category);
    }

    public String addQuestion(Question question) {
        questionRepo.save(question);
        return ("Question added successfully");
    }

    public String addAllQuestions(List<Question> questions) {
        questionRepo.saveAll(questions);
        return ("Question added successfully");
    }
}
