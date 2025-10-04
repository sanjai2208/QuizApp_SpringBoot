package com.sanjai.quizapp.repository;

import com.sanjai.quizapp.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {
    @Query("select q from Question q where LOWER(q.category) = LOWER(:category)")
    List<Question> findAllByCategory(@Param("category") String category);
}
