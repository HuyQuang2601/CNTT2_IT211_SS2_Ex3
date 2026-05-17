package com.ex3.service;

import com.ex3.model.Item;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ItemService {

    private final Map<Long, Item> database = new HashMap<>();

    public ItemService() {

        database.put(1L,
                new Item(1L, "Laptop", 10, 1500.0));

        database.put(2L,
                new Item(2L, "Mouse", 50, 20.0));
    }

    // GET BY ID
    public Item findById(Long id) {
        return database.get(id);
    }

    // CREATE
    public Item create(Item item) {

        database.put(item.getId(), item);

        return item;
    }

    // UPDATE
    public Item update(Long id, Item item) {

        Item oldItem = database.get(id);

        if (oldItem == null) {
            return null;
        }

        item.setId(id);

        database.put(id, item);

        return item;
    }

    // DELETE
    public boolean delete(Long id) {

        Item item = database.get(id);

        if (item == null) {
            return false;
        }

        database.remove(id);

        return true;
    }
}