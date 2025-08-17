package br.com.italo.restwithspring.mapper;

import br.com.italo.restwithspring.dto.PersonDTOV2;
import br.com.italo.restwithspring.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PersonV2Mapper {

    PersonV2Mapper INSTANCE = Mappers.getMapper(PersonV2Mapper.class);

    // CONVERSAO PALEATIVA ANTES DE CRIAR A COLUNA
    @Mapping(target = "birthDay", expression = "java(java.sql.Date.valueOf(java.time.LocalDate.now()))")
    PersonDTOV2 toPersonDTOV2(Person person);

    Person toPerson(PersonDTOV2 personDTOV2);
}
