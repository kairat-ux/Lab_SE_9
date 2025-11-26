package com.example.lab9.services;

import com.example.lab9.models.Country;
import com.example.lab9.models.Item;
import com.example.lab9.repositories.ItemRepository;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    private Item testItem;
    private Country testCountry;

    @BeforeEach
    void setUp() {
        testCountry = new Country();
        testCountry.setId(1L);
        testCountry.setName("USA");
        testCountry.setCode("US");

        testItem = new Item();
        testItem.setId(1L);
        testItem.setName("Laptop");
        testItem.setPrice(1000);
        testItem.setQuantity(5);
        testItem.setManufacturer(testCountry);
    }

    @Test
    void shouldGetAllItems() {
        Item item2 = new Item();
        item2.setId(2L);
        item2.setName("Phone");
        item2.setPrice(500);
        item2.setQuantity(10);
        item2.setManufacturer(testCountry);

        List<Item> items = Arrays.asList(testItem, item2);
        when(itemRepository.findAll()).thenReturn(items);

        List<Item> result = itemService.getAllItems();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Phone", result.get(1).getName());
        verify(itemRepository, times(1)).findAll();
    }

    @Test
    void shouldGetItemById() {
        when(itemRepository.findById(1L)).thenReturn(Optional.of(testItem));

        Item result = itemService.getItemById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(1000, result.getPrice());
        assertEquals(5, result.getQuantity());
        assertNotNull(result.getManufacturer());
        assertEquals("USA", result.getManufacturer().getName());
        verify(itemRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnNullWhenItemNotFound() {
        when(itemRepository.findById(999L)).thenReturn(Optional.empty());

        Item result = itemService.getItemById(999L);

        assertNull(result);
        verify(itemRepository, times(1)).findById(999L);
    }

    @Test
    void shouldSaveItem() {
        when(itemRepository.save(any(Item.class))).thenReturn(testItem);

        itemService.saveItem(testItem);

        verify(itemRepository, times(1)).save(testItem);
    }

    @Test
    void shouldDeleteItem() {
        doNothing().when(itemRepository).deleteById(1L);

        itemService.deleteItem(1L);

        verify(itemRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldVerifyManyToOneRelationship() {
        when(itemRepository.findById(1L)).thenReturn(Optional.of(testItem));

        Item result = itemService.getItemById(1L);

        assertNotNull(result.getManufacturer());
        assertEquals(1L, result.getManufacturer().getId());
        assertEquals("USA", result.getManufacturer().getName());
        assertEquals("US", result.getManufacturer().getCode());
    }
}