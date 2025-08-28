package com.comarch.szkolenia.FormUp.controllers.rest;

import com.comarch.szkolenia.FormUp.dao.ITreningDAO;
import com.comarch.szkolenia.FormUp.model.Trening;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/rest/api/v1/trainings")
@RequiredArgsConstructor
public class TreningApi {
    private final ITreningDAO treningDAO;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Trening>> getTrainingsByUserId(@PathVariable("userId") int userId) {
        List<Trening> trainings = treningDAO.findByUserId(userId);
        return ResponseEntity.ok(trainings);
    }

    @PostMapping
    public ResponseEntity<Trening> createTraining(@RequestBody Trening trening) {
        trening.setId(0);
        trening.setCreatedAt(LocalDateTime.now());

        return treningDAO.save(trening)
                .map(savedTraining -> ResponseEntity.status(HttpStatus.CREATED).body(savedTraining))
                .orElse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trening> updateTraining(@PathVariable("id") int id, @RequestBody Trening trening) {
        trening.setId(id);

        return treningDAO.save(trening)
                .map(updatedTraining -> ResponseEntity.ok(updatedTraining))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
