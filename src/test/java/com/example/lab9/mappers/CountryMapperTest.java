package com.example.lab9.mappers;

import com.example.lab9.dto.CountryDTO;
import com.example.lab9.models.Country;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;  // ← Только этот импорт!

@SpringBootTest
class CountryMapperTest {

    @Autowired
    private CountryMapper countryMapper;

    @Test
    void shouldConvertEntityToDTO() {
        Country country = new Country();
        country.setId(1L);
        country.setName("USA");
        country.setCode("US");

        CountryDTO dto = countryMapper.toDTO(country);

        assertNotNull(dto);                      // ← Из JUnit 5
        assertEquals(country.getId(), dto.getId());
        assertEquals("USA", dto.getName());
        assertEquals("US", dto.getCode());
    }

    @Test
    void shouldConvertDTOToEntity() {
        CountryDTO countryDto = new CountryDTO();
        countryDto.setId(1L);
        countryDto.setName("USA");
        countryDto.setCode("US");

        Country country = countryMapper.toEntity(countryDto);

        assertNotNull(country);
        assertEquals(countryDto.getId(), country.getId());
        assertEquals(countryDto.getName(), country.getName());
        assertEquals(countryDto.getCode(), country.getCode());
    }

    @Test
    void shouldConvertEntityListToDTOList() {
        Country country1 = new Country();
        country1.setId(1L);
        country1.setName("USA");
        country1.setCode("US");

        Country country2 = new Country();
        country2.setId(2L);
        country2.setName("Canada");
        country2.setCode("CA");

        Country country3 = new Country();
        country3.setId(3L);
        country3.setName("Mexico");
        country3.setCode("MX");

        List<Country> countries = Arrays.asList(country1, country2, country3);

        List<CountryDTO> dtos = countryMapper.toDTOList(countries);

        assertNotNull(dtos);
        assertEquals(3, dtos.size());

        assertEquals(country1.getId(), dtos.get(0).getId());
        assertEquals("USA", dtos.get(0).getName());
        assertEquals("US", dtos.get(0).getCode());

        assertEquals(country2.getId(), dtos.get(1).getId());
        assertEquals("Canada", dtos.get(1).getName());
    }

    @Test
    void shouldReturnNullWhenEntityIsNull() {
        CountryDTO dto = countryMapper.toDTO(null);
        assertNull(dto);

        Country country = countryMapper.toEntity(null);
        assertNull(country);
    }
}