package com.example.shop;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
    @PreAuthorize("hasRole('CLERK')")
    public String daily() {
        return "report for " + SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
