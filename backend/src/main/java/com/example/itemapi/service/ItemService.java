package com.example.itemapi.service;

import com.example.itemapi.dto.CreateItemRequest;
import com.example.itemapi.exception.ItemNotFoundException;
import com.example.itemapi.model.Item;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final Map<Long, Item> items = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public Item addItem(CreateItemRequest request) {
        long id = idSequence.getAndIncrement();
        Item item = new Item(
                id,
                request.getName().trim(),
                request.getDescription().trim(),
                request.getPrice(),
                request.getCategory().trim()
        );
        items.put(id, item);
        return item;
    }

    public Item getItemById(Long id) {
        Item item = items.get(id);
        if (item == null) {
            throw new ItemNotFoundException(id);
        }
        return item;
    }
}
