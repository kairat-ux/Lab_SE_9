package com.example.lab9.mappers;

import com.example.lab9.dto.ItemDTO;
import com.example.lab9.models.Item;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CountryMapper.class})
public interface ItemMapper {


    ItemDTO toDTO(Item item);

    Item toEntity(ItemDTO dto);

    List<ItemDTO> toDTOList(List<Item> items);

    List<Item> toEntityList(List<ItemDTO> dtos);
}