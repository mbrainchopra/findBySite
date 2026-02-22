package org.example.findbysite.repository;

import org.example.findbysite.entity.Item;
import org.example.findbysite.entity.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByUserUid(String userUid);

    // ✅ Correct Return Type
    List<Item> findTop10ByTypeOrderByIdDesc(ItemType itemType);
}