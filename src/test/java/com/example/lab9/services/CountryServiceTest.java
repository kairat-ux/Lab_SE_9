package com.example.lab9.services;

import com.example.lab9.models.Country;
import com.example.lab9.repositories.CountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CountryServiceTest {

    @Mock
    private CountryRepository countryRepository;

    @InjectMocks
    private CountryService countryService;

    private Country testCountry;

    @BeforeEach
    void setUp() {
        testCountry = new Country();
        testCountry.setId(1L);
        testCountry.setName("USA");
        testCountry.setCode("US");
    }

    @Test
    void shouldGetAllCountries() {
        Country country2 = new Country();
        country2.setId(2L);
        country2.setName("Canada");
        country2.setCode("CA");

        List<Country> countries = Arrays.asList(testCountry, country2);
        when(countryRepository.findAll()).thenReturn(countries);

        List<Country> result = countryService.getAllCountries();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("USA", result.get(0).getName());
        assertEquals("Canada", result.get(1).getName());
        verify(countryRepository, times(1)).findAll();
    }

    @Test
    void shouldGetCountryById() {
        when(countryRepository.findById(1L)).thenReturn(Optional.of(testCountry));

        Country result = countryService.getCountryById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("USA", result.getName());
        assertEquals("US", result.getCode());
        verify(countryRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnNullWhenCountryNotFound() {
        when(countryRepository.findById(999L)).thenReturn(Optional.empty());

        Country result = countryService.getCountryById(999L);

        assertNull(result);
        verify(countryRepository, times(1)).findById(999L);
    }
}