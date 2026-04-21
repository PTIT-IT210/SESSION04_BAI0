package com.restaurant.bai0.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OlderRepository {

    public String getData() {
        return "Data from Repository";
    }
}