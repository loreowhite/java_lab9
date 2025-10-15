package com.example.java_lab9.web;

import com.example.java_lab9.model.Item;
import com.example.java_lab9.repo.ItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin // чтобы фронт из браузера мог дергать наш REST
public class ShoppingController {

    private final ItemRepository repo;

    public ShoppingController(ItemRepository repo) {
        this.repo = repo;
        this.repo.seed(); // заполним стартовыми данными для удобства
    }

    // 1) Список покупок
    @GetMapping
    public List<Item> getAll() {
        return repo.findAll();
    }

    // 2) Добавить покупку (ожидаем JSON: {"title": "Хлеб"})
    @PostMapping
    public Item add(@RequestBody CreateItemRequest body) {
        return repo.add(body.title);
    }

    // 3) Удалить покупку по id
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable long id) {
        return repo.delete(id);
    }

    // 4) Отметить купленным / снять отметку
    // PATCH /api/items/3/purchased?value=true
    @PatchMapping("/{id}/purchased")
    public boolean markPurchased(@PathVariable long id, @RequestParam boolean value) {
        return repo.markPurchased(id, value);
    }

    // Простейший класс для тела запроса добавления
    public static class CreateItemRequest {
        public String title;
        public CreateItemRequest() { }
    }
}