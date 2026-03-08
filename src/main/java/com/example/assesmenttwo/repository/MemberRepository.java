package com.example.assesmenttwo.repository;

import com.example.assesmenttwo.models.MemberModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberModel, Long> {

    Optional<MemberModel> findByMemberPhoneNumber(String memberPhoneNumber);

    Optional<MemberModel> findByMemberNationalId(String memberNationalId);
}