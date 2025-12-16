package com.tuproyecto.cart.controller;

import com.tuproyecto.cart.model.CartItem;
import com.tuproyecto.cart.repository.CartRepository;
import com.tuproyecto.cart.assembler.CartItemAssembler;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartRepository repository;
    private final CartItemAssembler assembler;

    public CartController(CartRepository repository, CartItemAssembler assembler) {
        this.repository = repository;
        this.assembler = assembler;
    }

    @GetMapping
    public CollectionModel<EntityModel<CartItem>> getAll() {
        List<EntityModel<CartItem>> items = repository.findAll().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(items, linkTo(methodOn(CartController.class).getAll()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<CartItem> getOne(@PathVariable Long id) {
        CartItem item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));
        return assembler.toModel(item);
    }

    @PostMapping
    public EntityModel<CartItem> addItem(@RequestBody CartItem newItem) {
        CartItem savedItem = repository.save(newItem);
        return assembler.toModel(savedItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuantity(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        CartItem updatedItem = repository.findById(id)
                .map(item -> {
                    item.setQuantity(body.get("quantity"));
                    return repository.save(item);
                })
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));
        return ResponseEntity.ok(assembler.toModel(updatedItem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 🔴 MÉTODO RESTAURADO: Vaciar todo el carrito
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearCart() {
        repository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}