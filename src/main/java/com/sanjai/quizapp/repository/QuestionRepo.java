package com.sanjai.quizapp.repository;

import com.sanjai.quizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {
    @Query("select q from Question q where LOWER(q.category) = LOWER(:category)")
    List<Question> findAllByCategory(@Param("category") String category);

    @Query(value = "SELECT * from question WHERE LOWER(category) = LOWER(:category) ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("numQ") int numQ);
}
