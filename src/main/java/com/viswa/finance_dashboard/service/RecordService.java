package com.viswa.finance_dashboard.service;

import com.viswa.finance_dashboard.model.FinancialRecord;
import com.viswa.finance_dashboard.repository.RecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RecordService {

    @Autowired
    private RecordRepository repo;

    public FinancialRecord save(FinancialRecord record) {
        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public FinancialRecord update(Long id, FinancialRecord newRecord) {
        FinancialRecord record = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(newRecord.getAmount());
        record.setCategory(newRecord.getCategory());
        record.setType(newRecord.getType());
        record.setDate(newRecord.getDate());
        record.setDescription(newRecord.getDescription());

        return repo.save(record);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}