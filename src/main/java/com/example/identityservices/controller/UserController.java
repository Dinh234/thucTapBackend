package com.example.identityservices.controller;

import com.example.identityservices.dto.response.ApiResponse;
import com.example.identityservices.dto.request.UserCreationRequest;
import com.example.identityservices.dto.request.UserUpdateRequest;
import com.example.identityservices.entity.User;
import com.example.identityservices.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    ApiResponse <User> createUser(@RequestBody @Valid UserCreationRequest request){
        ApiResponse<User> apiResponse = new ApiResponse<>();
        apiResponse.setResult(userService.createRequest(request));
        return apiResponse;

    }
    @GetMapping
    List<User> getUser(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info("Username: {}",authentication.getName());
        authentication.getAuthorities().forEach(grantedAuthority -> log.info(grantedAuthority.getAuthority()));
        return userService.getUser();
    }
    @GetMapping("/{userId}")
    User getUser(@PathVariable("userId") String userId){
        return  userService.getUser(userId);
    }

    @PutMapping("/{userId}")
    User updateUser(@PathVariable ("userId") String userId, @RequestBody UserUpdateRequest request){
        return userService.updateUser(userId, request);

    }
    @DeleteMapping("/{userId}")
    String deleteUser(@PathVariable String userId){
        userService.deleteUser(userId);
        return "User has been deleted";
    }


}
