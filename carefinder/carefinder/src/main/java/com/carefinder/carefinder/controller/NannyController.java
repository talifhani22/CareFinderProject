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
@RequestMapping("/api/nannies")
public class NannyController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping
    public List<Map<String,Object>> getCreches(
            @RequestParam(required=false) String city,
            @RequestParam(required=false) String province) {
        String sql = "SELECT * FROM nannies WHERE city = ? AND province = ?";
        return jdbcTemplate.queryForList(sql, city, province);
    }
}