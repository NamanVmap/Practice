package com.example.jwtsecurity.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Test APIs")
@RestController
public class TestController {

    @Operation(summary = "Admin only API")
    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello Admin";
    }

    @Operation(summary = "User API")
    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello User";
    }
}
