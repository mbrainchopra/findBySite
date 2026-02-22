package org.example.findbysite.service;

import org.example.findbysite.entity.Item;
import org.example.findbysite.entity.ItemStatus;
import org.example.findbysite.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Item saveItem(Item item, MultipartFile imageFile) throws IOException {

        // Auto ticket number
        item.setTicketNo("TCK" + System.currentTimeMillis());

        // Default values
        item.setCreatedAt(LocalDateTime.now());
        item.setStatus(ItemStatus.NOT_COLLECTED);

        // Image Upload
        if (!imageFile.isEmpty()) {

            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            new File(uploadDir).mkdirs();

            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

            File saveFile = new File(uploadDir + fileName);
            imageFile.transferTo(saveFile);

            item.setImageName(fileName);
        }

        return itemRepository.save(item);
    }
}