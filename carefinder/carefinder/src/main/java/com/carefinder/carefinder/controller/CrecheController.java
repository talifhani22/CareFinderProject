package com.carefinder.carefinder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/creches")
public class CrecheController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping
    public List<Map<String,Object>> getCreches(
            @RequestParam(required=false) String city,
            @RequestParam(required=false) String category) {
        String sql = "SELECT * FROM creches WHERE city = ? AND category = ?";
        return jdbcTemplate.queryForList(sql, city, category);
    }
}
