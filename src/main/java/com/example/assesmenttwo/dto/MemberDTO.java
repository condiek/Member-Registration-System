package com.example.assesmenttwo.dto;

import com.example.assesmenttwo.models.MemberModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberDTO {

    private String firstName;
    private String lastName;
    private String memberPhoneNumber;
    private String memberNationalId;
    private String systemId;

    public MemberDTO(){}

    public MemberDTO(MemberModel memberModel){
        this.firstName = memberModel.getFirstName();
        this.lastName = memberModel.getLastName();
        this.memberPhoneNumber = memberModel.getMemberPhoneNumber();
        this.memberNationalId = memberModel.getMemberNationalId();
        this.systemId = getSystemId();
    }

    public MemberModel toEntity(){
        MemberModel member = new MemberModel();
        member.setFirstName(this.firstName);
        member.setLastName(this.lastName);
        member.setMemberPhoneNumber(this.memberPhoneNumber);
        member.setMemberNationalId(this.memberNationalId);
        return member;
    }
}