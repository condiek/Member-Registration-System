package com.example.assesmenttwo.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class RegisterMemberRequestDTO {

    private MemberDTO memberDTO;
    private NextOfKinDTO nextOfKinDTO;
    private List<DependantDTO> dependantDTOList;
}