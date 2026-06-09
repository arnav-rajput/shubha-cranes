package com.shubhacranes.backend.repository;

import com.shubhacranes.backend.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
}