package com.foodorderingsystem.demo.controller

import com.foodorderingsystem.demo.entity.FoodItem
import com.foodorderingsystem.demo.repository.FoodItemRepository
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/food")
class FoodController(
    private val repo: FoodItemRepository,
    private val jdbcTemplate: JdbcTemplate
) {

    // ✅ Check DB name (debug)
    @GetMapping("/db")
    fun checkDb(): String {
        return jdbcTemplate.queryForObject("SELECT DB_NAME()", String::class.java)!!
    }

    // ✅ Raw SQL (already working)
    @GetMapping("/raw")
    fun getRaw(): List<Map<String, Any>> {
        return jdbcTemplate.queryForList("SELECT * FROM dbo.FoodItems")
    }

    // ✅ Normal JPA (clean JSON now)
    @GetMapping
    fun getAll(): List<FoodItem> {
        println("🔥 getAll() CALLED")
        return repo.findAll()
    }

    @GetMapping("/test-jpa")
    fun testJpa(): List<FoodItem> {
        return repo.findAll()
    }

    @GetMapping("/jpa-db")
    fun checkJpaDb(): String {
        return jdbcTemplate.queryForObject("SELECT DB_NAME()", String::class.java)!!
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): FoodItem {
        return repo.findById(id).orElseThrow {
            RuntimeException("Food not found with id: $id")
        }
    }

    @PostMapping
    fun addFood(@RequestBody food: FoodItem): FoodItem {
        return repo.save(food)
    }

    @PutMapping("/{id}")
    fun updateFood(
        @PathVariable id: Long,
        @RequestBody updated: FoodItem
    ): FoodItem {
        val existing = repo.findById(id).orElseThrow {
            RuntimeException("Food not found with id: $id")
        }

        val newFood = existing.copy(
            foodName = updated.foodName,
            price = updated.price,
            category = updated.category,
            stock = updated.stock
        )

        return repo.save(newFood)
    }

    @DeleteMapping("/{id}")
    fun deleteFood(@PathVariable id: Long) {
        repo.deleteById(id)
    }
}