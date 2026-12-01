package com.example.student.controller;
import com.example.student.configuration.OpenApiConfiguration;
import com.example.student.dto.user.UserRequest;
import com.example.student.dto.user.UserResponse;
import com.example.student.dto.user.UserResponseList;
import com.example.student.mapper.UserMapper;
import com.example.student.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = OpenApiConfiguration.BEARER_AUTH)
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class UserController {
    private final UserService userService;

    @GetMapping
    public UserResponseList getAllUsers() {
        return userService.findAll();
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@RequestBody UserRequest userRequest) {
        UserResponse response = userService.updateUser(userRequest);
        log.info("Updated user");
        return response;
    }

    @PostMapping("/save")
    public UserResponse save(@RequestBody UserRequest userRequest) {
        UserResponse response = userService.save(userRequest);
        log.info("Created user");
        return response;
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        userService.deleteById(id);
        log.info("Processed user deletion for ID {}", id);
    }
}
