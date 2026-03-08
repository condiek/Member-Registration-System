package com.example.assesmenttwo.repository;

import com.example.assesmenttwo.models.DependantModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DependantRepository extends JpaRepository<DependantModel, Long> {

    List<DependantModel> findByMemberSystemId(Long systemId);

}