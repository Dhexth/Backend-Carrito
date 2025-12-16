package com.tuproyecto.cart.service;

import com.tuproyecto.cart.model.CartItem;
import com.tuproyecto.cart.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {
    @Autowired private CartRepository repository;

    public List<CartItem> findAll() { return repository.findAll(); }
    
    public CartItem findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Item no encontrado"));
    }

    public CartItem save(CartItem item) { return repository.save(item); }

    public void delete(Long id) { repository.deleteById(id); }

    public void clearCart() { repository.deleteAll(); }
}