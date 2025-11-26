package com.example.lab9.mappers;


import com.example.lab9.dto.CountryDTO;
import com.example.lab9.models.Country;
import org.mapstruct.Mapper;

import javax.swing.text.html.parser.Entity;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDTO toDTO(Country country);


    Country toEntity(CountryDTO dto);

    List<CountryDTO> toDTOList(List<Country> countries);

    List<Country> toEntityList(List<CountryDTO> dtos);
}
