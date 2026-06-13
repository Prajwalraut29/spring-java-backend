package com.example.todoapp.repository;

import com.example.todoapp.model.Todo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;

    public TodoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Todo> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM todos",
                (rs, rowNum) -> new Todo(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("priority"),
                        rs.getBoolean("completed"),
                        rs.getLong("user_id")));
    }

    public List<Todo> findByUserId(long userId) {
        return jdbcTemplate.query(
                "SELECT * FROM todos WHERE user_id = ?",
                new Object[]{userId},
                (rs, rowNum) -> new Todo(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("priority"),
                        rs.getBoolean("completed"),
                        rs.getLong("user_id")));
    }

    public void save(String title, String category, String priority, Long userId) {
        jdbcTemplate.update(
                "INSERT INTO todos(title, category, priority, user_id) VALUES(?, ?, ?, ?)",
                title,
                category,
                priority,
                userId);
    }
}