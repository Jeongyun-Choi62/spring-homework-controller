package com.springboot.coffee;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1/coffees")
public class CoffeeController {
    private final Map<Long, Map<String, Object>> coffees = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> coffee1 = new HashMap<>();
        long coffeeId = 1L;
        coffee1.put("coffeeId", coffeeId);
        coffee1.put("korName", "바닐라 라떼");
        coffee1.put("engName", "Vanilla Latte");
        coffee1.put("price", 4500);

        coffees.put(coffeeId, coffee1);
    }




    @PutMapping("/{coffee-id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable("coffee-id") long coffeeId) {


        if(!coffees.containsKey(coffeeId)){
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> coffee = coffees.get(coffeeId);
        coffee.put("price", 5000);
        coffee.put("korName", "바닐라 빈 라떼");

        return ResponseEntity.ok(coffee);

    }

    @DeleteMapping("/{coffee-id}")
    public ResponseEntity delete(@PathVariable("coffee-id") long coffeeId) {
        if(!coffees.containsKey(coffeeId)){
            return ResponseEntity.notFound().build();
        }
        coffees.remove(coffeeId);
        return ResponseEntity.noContent().build();
    }





}
