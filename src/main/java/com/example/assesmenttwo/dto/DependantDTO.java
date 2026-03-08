package com.example.assesmenttwo.dto;

import com.example.assesmenttwo.models.DependantModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DependantDTO {

    private String firstName;
    private String lastName;
    private String dependantPhoneNumber;
    private String systemId;

    public DependantDTO(){}

    public DependantDTO(DependantModel dependantModel){
        this.firstName = dependantModel.getFirstName();
        this.lastName = dependantModel.getLastName();
        this.dependantPhoneNumber = dependantModel.getDependantPhoneNumber();
        this.systemId = getSystemId();
    }

    public DependantModel toEntity(){
        DependantModel dependant = new DependantModel();
        dependant.setFirstName(this.firstName);
        dependant.setLastName(this.lastName);
        dependant.setDependantPhoneNumber(this.dependantPhoneNumber);
        return dependant;
    }
}