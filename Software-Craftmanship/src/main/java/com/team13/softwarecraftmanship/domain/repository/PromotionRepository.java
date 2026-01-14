package com.team13.softwarecraftmanship.domain.repository;

import java.util.List;

import com.team13.softwarecraftmanship.domain.model.Promotion;

public interface PromotionRepository {
    List<Promotion> findAll();
    
}
