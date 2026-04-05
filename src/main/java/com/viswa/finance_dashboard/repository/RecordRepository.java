package com.viswa.finance_dashboard.repository;

import com.viswa.finance_dashboard.model.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {
}