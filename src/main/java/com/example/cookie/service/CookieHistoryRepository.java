package com.example.cookie.service;

import com.example.cookie.model.CookieHistory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CookieHistoryRepository extends JpaRepository<CookieHistory, Long> {
    List<CookieHistory> findTop10ByOrderByIdDesc();
}
