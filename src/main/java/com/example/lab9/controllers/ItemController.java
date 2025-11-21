package com.example.lab9.controllers;

import com.example.lab9.models.Item;
import com.example.lab9.services.CountryService;
import com.example.lab9.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;
    private final CountryService countryService;

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "home";
    }

    @GetMapping("/item/add")
    public String addItemPage(Model model) {
        model.addAttribute("countries", countryService.getAllCountries());
        return "add-item";
    }

    @PostMapping("/item/add")
    public String addItem(@RequestParam String name,
                          @RequestParam int price,
                          @RequestParam int quantity,
                          @RequestParam Long manufacturerId) {
        Item item = new Item();
        item.setName(name);
        item.setPrice(price);
        item.setQuantity(quantity);
        item.setManufacturer(countryService.getCountryById(manufacturerId));
        itemService.saveItem(item);
        return "redirect:/";
    }

    @GetMapping("/item/edit/{id}")
    public String editItemPage(@PathVariable Long id, Model model) {
        model.addAttribute("item", itemService.getItemById(id));
        model.addAttribute("countries", countryService.getAllCountries());
        return "edit-item";
    }

    @PostMapping("/item/edit")
    public String editItem(@RequestParam Long id,
                           @RequestParam String name,
                           @RequestParam int price,
                           @RequestParam int quantity,
                           @RequestParam Long manufacturerId) {
        Item item = itemService.getItemById(id);
        if (item != null) {
            item.setName(name);
            item.setPrice(price);
            item.setQuantity(quantity);
            item.setManufacturer(countryService.getCountryById(manufacturerId));
            itemService.saveItem(item);
        }
        return "redirect:/";
    }

    @PostMapping("/item/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return "redirect:/";
    }
}