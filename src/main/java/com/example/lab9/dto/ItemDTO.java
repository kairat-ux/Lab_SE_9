package com.example.lab9.dto;

import com.example.lab9.models.Country;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemDTO {
    private Long id;

    private String name;

    private int price;

    private int quantity;

    private CountryDTO manufacturer;

}
