package com.sanjai.quizapp.controller;

import com.sanjai.quizapp.Question;
import com.sanjai.quizapp.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    private QuestionService questionService;
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }
    @GetMapping("allQuestions")
    public List<Question> getAllQuestion(){
        return questionService.getAllQuestions();
    }
    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category);
    }


    @PostMapping("add")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }
    @PostMapping("addListOfQuestions")
    public String addListOfQuestion(@RequestBody List<Question> questions){
        return questionService.addAllQuestions(questions);
    }

}
