package org.example.findbysite.controller;

import jakarta.validation.Valid;
import org.example.findbysite.entity.*;
import org.example.findbysite.repository.LocationRepository;
import org.example.findbysite.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@Controller
public class ItemController {

    private final ItemService itemService;
    private final LocationRepository locationRepository;

    public ItemController(ItemService itemService,
                          LocationRepository locationRepository) {
        this.itemService = itemService;
        this.locationRepository = locationRepository;
    }

    @GetMapping("/add-ticket")
    public String showForm(Model model) {
        model.addAttribute("item", new Item());
        model.addAttribute("types", ItemType.values());
        model.addAttribute("locations", locationRepository.findAll());
        return "add-ticket";
    }
    @PostMapping("/save-ticket")
    public String saveTicket(@Valid @ModelAttribute("item") Item item,
                             BindingResult result,
                             @RequestParam("locationName") String locationName,
                             @RequestParam("imageFile") MultipartFile imageFile,
                             Principal principal,
                             Model model) throws IOException {

        if (principal == null) {
            return "redirect:/login";
        }

        // Set logged in user
        String userUid = principal.getName();
        item.setUserUid(userUid);

        // Manual location validation
        if (locationName == null || locationName.isBlank()) {
            result.rejectValue("location", "error.item", "Location is required");
        }

        if (result.hasErrors()) {
            model.addAttribute("types", ItemType.values());
            model.addAttribute("locations", locationRepository.findAll());
            return "add-ticket";
        }

        Location location = locationRepository
                .findByNameIgnoreCase(locationName)
                .orElseGet(() -> locationRepository.save(
                        Location.builder().name(locationName).build()
                ));

        item.setLocation(location);

        itemService.saveItem(item, imageFile);

        return "redirect:/home";
    }

    @PostMapping("/add-location")
    public String addLocation(@RequestParam("locationName") String locationName) {

        if (!locationRepository.findByNameIgnoreCase(locationName).isPresent()) {
            Location location = Location.builder()
                    .name(locationName)
                    .build();
            locationRepository.save(location);
        }

        return "redirect:/add-ticket";
    }
}