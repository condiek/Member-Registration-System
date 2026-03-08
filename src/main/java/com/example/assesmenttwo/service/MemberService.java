package com.example.assesmenttwo.service;

import com.example.assesmenttwo.dto.*;
import com.example.assesmenttwo.models.*;
import com.example.assesmenttwo.repository.DependantRepository;
import com.example.assesmenttwo.repository.MemberRepository;
import com.example.assesmenttwo.repository.NextOfKinRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final NextOfKinRepository nextOfKinRepository;
    private final DependantRepository dependantRepository;

    public MemberService(MemberRepository memberRepository,
                         NextOfKinRepository nextOfKinRepository,
                         DependantRepository dependantRepository){

        this.memberRepository = memberRepository;
        this.nextOfKinRepository = nextOfKinRepository;
        this.dependantRepository = dependantRepository;
    }

    @Transactional
    public MemberDetailsDTO registerMember(RegisterMemberRequestDTO request){

        // 1️⃣ Save Member
        MemberModel member = request.getMemberDTO().toEntity();
        MemberModel savedMember = memberRepository.save(member);

        // 2️⃣ Save Next Of Kin
        NextOfKinModel kin = request.getNextOfKinDTO().toEntity();
        kin.setMembers((List<MemberModel>) savedMember);
        nextOfKinRepository.save(kin);

        // 3️⃣ Save Dependants
        List<DependantDTO> dependantDTOList = request.getDependantDTOList();
        List<DependantDTO> savedDependants = new ArrayList<>();

        if(dependantDTOList != null){

            if(dependantDTOList.size() > 6){
                throw new RuntimeException("Maximum 6 dependants allowed");
            }

            for(DependantDTO dto : dependantDTOList){

                DependantModel dependant = dto.toEntity();
                dependant.setMember(savedMember);

                DependantModel savedDependant = dependantRepository.save(dependant);

                savedDependants.add(new DependantDTO(savedDependant));
            }
        }

        return new MemberDetailsDTO(
                new MemberDTO(savedMember),
                new NextOfKinDTO(kin),
                savedDependants
        );
    }
}