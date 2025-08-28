package com.comarch.szkolenia.FormUp.controllers.rest;

import com.comarch.szkolenia.FormUp.services.IAuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationApi {
    private final IAuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {
        try {
            authenticationService.authenticate(username, password);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        authenticationService.logout();
        return ResponseEntity.ok().build();
    }
}
