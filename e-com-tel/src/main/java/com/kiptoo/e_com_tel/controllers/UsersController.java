package com.kiptoo.e_com_tel.controllers;

import com.kiptoo.e_com_tel.Dtos.UsersDto;
import com.kiptoo.e_com_tel.Response.UsersResponse;
import com.kiptoo.e_com_tel.models.Users;
import com.kiptoo.e_com_tel.service.Users.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    UsersService usersService;



    @PostMapping("/login")
    public String login(@RequestBody UsersDto usersDto){
        return usersService.login(usersDto);
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<Users> users = usersService.getAllUsers();
            if (users == null || users.isEmpty()) {
                return new ResponseEntity<>(Map.of("message", "No users found"), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (Exception e) {
            // Returns the actual error message to Postman
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            Users user = usersService.getUserById(id);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/users")
    public ResponseEntity<?> addUser(@RequestBody UsersDto usersDto) {
        try {
            UsersResponse response = usersService.saveUser(usersDto);
            return ResponseEntity.status(Math.toIntExact(response.getStatusCode())).body(response);
        } catch (Exception e) {
            // Returns the actual error (e.g., "Role not found", "Email exists")
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            usersService.deleteUser(id);
            return new ResponseEntity<>(Map.of("message", "User deleted successfully"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}