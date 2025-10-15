package com.example.java_lab9.repo;

import com.example.java_lab9.model.Item;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ItemRepository {
    private List<Item> items = new ArrayList<>();
    private long nextId = 1;

    public List<Item> findAll() {
        return items;
    }

    public Item add(String title) {
        Item item = new Item(nextId++, title, false);
        items.add(item);
        return item;
    }

    public boolean delete(long id) {
        return items.removeIf(i -> i.id == id);
    }

    public boolean markPurchased(long id, boolean value) {
        for (Item i : items) {
            if (i.id == id) {
                i.purchased = value;
                return true;
            }
        }
        return false;
    }

    public void seed() {
        if (items.isEmpty()) {
            add("Хлеб");
            add("Молоко");
            add("Яблоки");
        }
    }
}