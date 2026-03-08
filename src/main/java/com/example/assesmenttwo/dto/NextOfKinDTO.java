package com.example.assesmenttwo.dto;

import com.example.assesmenttwo.models.NextOfKinModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NextOfKinDTO {

    private String firstName;
    private String lastName;
    private String nextOfKinPhoneNumber;
    private String nextOfKinNationalId;
    private String systemId;

    public NextOfKinDTO(){}

    public NextOfKinDTO(NextOfKinModel nextOfKinModel){
        this.firstName = nextOfKinModel.getFirstName();
        this.lastName = nextOfKinModel.getLastName();
        this.nextOfKinPhoneNumber = nextOfKinModel.getNextOfKinPhoneNumber();
        this.nextOfKinNationalId = nextOfKinModel.getNextOfKinNationalId();
        this.systemId = getSystemId();
    }

    public NextOfKinModel toEntity(){
        NextOfKinModel kin = new NextOfKinModel();
        kin.setFirstName(this.firstName);
        kin.setLastName(this.lastName);
        kin.setNextOfKinPhoneNumber(this.nextOfKinPhoneNumber);
        kin.setNextOfKinNationalId(this.nextOfKinNationalId);
        return kin;
    }
}