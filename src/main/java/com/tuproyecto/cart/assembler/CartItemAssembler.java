package com.tuproyecto.cart.assembler;

import com.tuproyecto.cart.controller.CartController;
import com.tuproyecto.cart.model.CartItem;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class CartItemAssembler implements RepresentationModelAssembler<CartItem, EntityModel<CartItem>> {

    @Override
    public EntityModel<CartItem> toModel(CartItem item) {
        return EntityModel.of(item,
            // Link al detalle (Self) - Asegúrate que el método en el controller se llame getOne
            linkTo(methodOn(CartController.class).getOne(item.getId())).withSelfRel(),
            // Link a la lista completa
            linkTo(methodOn(CartController.class).getAll()).withRel("cartItems")
        );
    }
}