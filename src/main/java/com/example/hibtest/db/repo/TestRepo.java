package com.example.hibtest.db.repo;

import com.example.hibtest.db.entity.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepo extends JpaRepository<TestEntity, Long> {
}
