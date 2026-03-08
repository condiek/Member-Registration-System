package com.example.assesmenttwo.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class MemberDetailsDTO {

    private MemberDTO memberDTO;
    private NextOfKinDTO nextOfKinDTO;
    private List<DependantDTO> dependantDTOList;

    public MemberDetailsDTO(MemberDTO memberDTO,
                            NextOfKinDTO nextOfKinDTO,
                            List<DependantDTO> dependantDTOList){

        this.memberDTO = memberDTO;
        this.nextOfKinDTO = nextOfKinDTO;
        this.dependantDTOList = dependantDTOList;
    }
}