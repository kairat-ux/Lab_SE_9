package com.example.lab9.mappers;

import com.example.lab9.dto.CountryDTO;
import com.example.lab9.dto.ItemDTO;
import com.example.lab9.models.Country;
import com.example.lab9.models.Item;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ItemMapperTest {

    @Autowired
    private ItemMapper itemMapper;

    @Test
    void shouldConvertEntityToDTO() {

        Country country = new Country();
        country.setId(1L);
        country.setName("USA");
        country.setCode("US");


        Item item = new Item();
        item.setId(1L);
        item.setName("Laptop");
        item.setPrice(1000);
        item.setQuantity(5);
        item.setManufacturer(country);


        ItemDTO dto = itemMapper.toDTO(item);


        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("Laptop", dto.getName());
        assertEquals(1000, dto.getPrice());
        assertEquals(5, dto.getQuantity());


        assertNotNull(dto.getManufacturer());
        assertEquals(1L, dto.getManufacturer().getId());
        assertEquals("USA", dto.getManufacturer().getName());
        assertEquals("US", dto.getManufacturer().getCode());
    }

    @Test
    void shouldConvertDTOToEntity() {

        CountryDTO countryDTO = new CountryDTO();
        countryDTO.setId(1L);
        countryDTO.setName("USA");
        countryDTO.setCode("US");


        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setId(1L);
        itemDTO.setName("Laptop");
        itemDTO.setPrice(1000);
        itemDTO.setQuantity(5);
        itemDTO.setManufacturer(countryDTO);


        Item item = itemMapper.toEntity(itemDTO);


        assertNotNull(item);
        assertEquals(1L, item.getId());
        assertEquals("Laptop", item.getName());
        assertEquals(1000, item.getPrice());
        assertEquals(5, item.getQuantity());


        assertNotNull(item.getManufacturer());
        assertEquals(1L, item.getManufacturer().getId());
        assertEquals("USA", item.getManufacturer().getName());
        assertEquals("US", item.getManufacturer().getCode());
    }

    @Test
    void shouldConvertEntityListToDTOList() {
        // Создаем Country
        Country usa = new Country();
        usa.setId(1L);
        usa.setName("USA");
        usa.setCode("US");

        Country china = new Country();
        china.setId(2L);
        china.setName("China");
        china.setCode("CN");


        Item item1 = new Item();
        item1.setId(1L);
        item1.setName("Laptop");
        item1.setPrice(1000);
        item1.setQuantity(5);
        item1.setManufacturer(usa);

        Item item2 = new Item();
        item2.setId(2L);
        item2.setName("Phone");
        item2.setPrice(500);
        item2.setQuantity(10);
        item2.setManufacturer(china);

        Item item3 = new Item();
        item3.setId(3L);
        item3.setName("Tablet");
        item3.setPrice(300);
        item3.setQuantity(8);
        item3.setManufacturer(usa);

        List<Item> items = Arrays.asList(item1, item2, item3);


        List<ItemDTO> dtos = itemMapper.toDTOList(items);


        assertNotNull(dtos);
        assertEquals(3, dtos.size());


        assertEquals(1L, dtos.get(0).getId());
        assertEquals("Laptop", dtos.get(0).getName());
        assertEquals(1000, dtos.get(0).getPrice());
        assertNotNull(dtos.get(0).getManufacturer());
        assertEquals("USA", dtos.get(0).getManufacturer().getName());


        assertEquals(2L, dtos.get(1).getId());
        assertEquals("Phone", dtos.get(1).getName());
        assertNotNull(dtos.get(1).getManufacturer());
        assertEquals("China", dtos.get(1).getManufacturer().getName());
    }

    @Test
    void shouldReturnNullWhenEntityIsNull() {

        ItemDTO dto = itemMapper.toDTO(null);
        assertNull(dto);


        Item item = itemMapper.toEntity(null);
        assertNull(item);
    }
}