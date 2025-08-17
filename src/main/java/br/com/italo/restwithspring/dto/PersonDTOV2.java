package br.com.italo.restwithspring.dto;

import br.com.italo.restwithspring.serializer.GenderSerializer;
import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@JsonPropertyOrder({"id", "first_name", "last_name", "address", "gender", "birthDay", "phoneNumber"})
public class PersonDTOV2 extends RepresentationModel<PersonDTOV2> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("last_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String lastName;
    
    private String phoneNumber;
    private String address;
    
    @JsonSerialize(using = GenderSerializer.class)
    private String gender;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthDay;
}