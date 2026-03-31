package com.foodorderingsystem.demo.controller

import com.foodorderingsystem.demo.dto.LoginRequest
import com.foodorderingsystem.demo.entity.User
import com.foodorderingsystem.demo.repository.UserRepository
import com.foodorderingsystem.demo.dto.RegisterRequest
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/auth")
class AuthController(
    private val userRepository: UserRepository
) {

    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): String {

        // check if username already exists
        if (userRepository.existsByUsername(request.username)) {
            return "Username already taken!"
        }

        // create new user
        val user = User(
            username = request.username,
            password = request.password
        )

        // save to database
        userRepository.save(user)

        return "Register success!"
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): String {

        val user = userRepository.findByUsername(request.username)

        if (user == null) {
            return "User not found!"
        }

        if (user.password != request.password) {
            return "Wrong password!"
        }

        return "Login success!"
    }
}