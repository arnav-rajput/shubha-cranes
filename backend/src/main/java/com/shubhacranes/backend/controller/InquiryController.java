package com.shubhacranes.backend.controller;

import com.shubhacranes.backend.entity.Inquiry;
import com.shubhacranes.backend.service.InquiryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    public InquiryController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @PostMapping
    public Inquiry createInquiry(@RequestBody Inquiry inquiry) {

        System.out.println(inquiry.getName());
        System.out.println(inquiry.getEmail());
        System.out.println(inquiry.getMessage());

        return inquiryService.saveInquiry(inquiry);
    }
}