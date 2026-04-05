package com.viswa.finance_dashboard.service;

import com.viswa.finance_dashboard.model.FinancialRecord;
import com.viswa.finance_dashboard.repository.RecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {
    @Autowired
    private RecordRepository repo;

    public Map<String, Double> getCategorySummary() {
        List<FinancialRecord> records = repo.findAll();
        Map<String, Double> result = new HashMap<>();
        for (FinancialRecord r : records) {
            result.put(
                    r.getCategory(),
                    result.getOrDefault(r.getCategory(), 0.0) + r.getAmount());
        }
        return result;
    }
}