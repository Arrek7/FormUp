package com.comarch.szkolenia.FormUp.controllers.rest;

import com.comarch.szkolenia.FormUp.dao.IExercise;
import com.comarch.szkolenia.FormUp.model.Exercise;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/v1/exercises")
@RequiredArgsConstructor
public class ExerciseApi {
    private final IExercise exerciseDAO;

    @GetMapping
    public ResponseEntity<List<Exercise>> getAllExercises() {
        List<Exercise> exercises = exerciseDAO.findAll();
        return ResponseEntity.ok(exercises);
    }

    @GetMapping("/names")
    public ResponseEntity<List<String>> getExerciseNames() {
        List<String> exerciseNames = exerciseDAO.findDistinctNames();
        return ResponseEntity.ok(exerciseNames);
    }
}
