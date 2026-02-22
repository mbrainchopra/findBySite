package org.example.findbysite.controller;

import org.example.findbysite.entity.Item;
import org.example.findbysite.entity.ItemStatus;
import org.example.findbysite.entity.ItemType;
import org.example.findbysite.entity.User;
import org.example.findbysite.repository.ItemRepository;
import org.example.findbysite.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class HomeController {

    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public HomeController(ItemRepository itemRepository,
                          UserRepository userRepository) {
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
    }
    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("lostItems",
                itemRepository.findTop10ByTypeOrderByIdDesc(ItemType.LOST));

        model.addAttribute("foundItems",
                itemRepository.findTop10ByTypeOrderByIdDesc(ItemType.FOUND));

        return "index";
    }

    @PostMapping("/mark-found")
    public String markAsFound(@RequestParam Long ticketId) {
        Item item = itemRepository.findById(ticketId).orElseThrow();
        item.setStatus(ItemStatus.COLLECTED);
        itemRepository.save(item);
        return "redirect:/home";
    }
    @GetMapping("/home")
    public String home(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        // 🔥 principal.getName() = email
        String email = principal.getName();

        // 🔥 Fetch user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Send name to Thymeleaf
        model.addAttribute("name", user.getName());

        // Fetch tickets
        List<Item> myItems = itemRepository.findByUserUid(email);

        model.addAttribute("myItems", myItems);

        return "home";
    }
}