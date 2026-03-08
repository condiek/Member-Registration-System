package com.example.assesmenttwo.repository;

import com.example.assesmenttwo.models.NextOfKinModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NextOfKinRepository extends JpaRepository<NextOfKinModel, Long> {
}