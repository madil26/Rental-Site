package com.madil.resort.repository;

import com.madil.resort.model.ResortModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResortRepository extends JpaRepository<ResortModel, Long> {
    List<ResortModel> findByCity(String city);
}
