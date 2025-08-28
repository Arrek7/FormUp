package com.comarch.szkolenia.FormUp.controllers.rest;

import com.comarch.szkolenia.FormUp.dao.IUserDAO;
import com.comarch.szkolenia.FormUp.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/rest/api/v1/session")
@RequiredArgsConstructor
public class SessionApi {
    private final IUserDAO userDAO;

    @GetMapping("/current-user")
    public ResponseEntity<User> getCurrentUser(HttpSession session) {
        String currentLogin = (String) session.getAttribute("currentUser");

        if (currentLogin == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return userDAO.getByLogin(currentLogin)
                .map(user -> {
                    user.setPassword(null); // Ukryj hasło
                    return ResponseEntity.ok(user);
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/status")
    public ResponseEntity<Boolean> isLoggedIn(HttpSession session) {
        boolean isLoggedIn = session.getAttribute("currentUser") != null;
        return ResponseEntity.ok(isLoggedIn);
    }
}
