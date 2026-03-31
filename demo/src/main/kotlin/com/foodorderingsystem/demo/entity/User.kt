package com.foodorderingsystem.demo.entity

import jakarta.persistence.*

@Entity
@Table(name = "Users")
data class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val username: String,
    val password: String
)