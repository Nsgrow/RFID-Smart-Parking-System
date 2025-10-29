package com.toll.demo.repository;

import com.toll.demo.entity.ReaderDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReaderDetailsRepository extends JpaRepository<ReaderDetails, String> {
}
