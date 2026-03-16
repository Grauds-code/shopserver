package org.kristaps.shopserver.controllers;

import org.kristaps.shopserver.models.UserModel;
import org.kristaps.shopserver.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequiredArgsConstructor

@CrossOrigin(origins = { "*" }, allowedHeaders = "*", methods = { RequestMethod.GET, RequestMethod.POST,
        RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS })
public class UserControllers {

    private final UserService userService;

    @PostMapping("/api/v1/user")
    public ResponseEntity<Long> createUser(@RequestBody UserModel user) {
        Long id = userService.createUser(user);
        return new ResponseEntity<>(id, HttpStatus.CREATED);
    }

    @GetMapping("/api/v1/user/{email}")
    public ResponseEntity<Boolean> existsByEmail(@PathVariable String email) {
        return new ResponseEntity<>(userService.existsByEmail(email), HttpStatus.OK);
    }

    @GetMapping("/api/v1/user")
    public ResponseEntity<Long> getUserIdByEmail(@RequestParam String email, @RequestParam String password) {
        Long id = userService.findByEmailAndPassword(email, password);
        return new ResponseEntity<>(id, HttpStatus.OK);
    }

}
