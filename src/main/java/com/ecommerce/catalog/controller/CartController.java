package com.ecommerce.catalog.controller;

import com.ecommerce.catalog.dto.AddItemToCartDTO;
import com.ecommerce.catalog.dto.CartDTO;
import com.ecommerce.catalog.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/carts")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * Créer un nouveau panier
     * POST /api/carts
     */
    @PostMapping
    public ResponseEntity<CartDTO> createCart() {
        try {
            CartDTO cart = cartService.createCart();
            return new ResponseEntity<>(cart, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Récupérer tous les paniers
     * GET /api/carts
     */
    @GetMapping
    public ResponseEntity<List<CartDTO>> getAllCarts() {
        List<CartDTO> carts = cartService.getAllCarts();
        return new ResponseEntity<>(carts, HttpStatus.OK);
    }

    /**
     * Récupérer un panier par son ID
     * GET /api/carts/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CartDTO> getCartById(@PathVariable Long id) {
        try {
            CartDTO cart = cartService.getCartById(id);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Récupérer le total d'un panier
     * GET /api/carts/{id}/total
     */
    @GetMapping("/{id}/total")
    public ResponseEntity<BigDecimal> getCartTotal(@PathVariable Long id) {
        try {
            BigDecimal total = cartService.getCartTotal(id);
            return new ResponseEntity<>(total, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Ajouter un produit au panier
     * POST /api/carts/{cartId}/items
     */
    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartDTO> addItemToCart(@PathVariable Long cartId,
                                                 @Valid @RequestBody AddItemToCartDTO addItemDTO) {
        try {
            CartDTO cart = cartService.addItemToCart(cartId, addItemDTO);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Modifier la quantité d'un produit dans le panier
     * PUT /api/carts/{cartId}/items/{productId}
     */
    @PutMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartDTO> updateItemQuantity(@PathVariable Long cartId,
                                                      @PathVariable Long productId,
                                                      @RequestParam Integer quantity) {
        try {
            CartDTO cart = cartService.updateItemQuantity(cartId, productId, quantity);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Supprimer un produit du panier
     * DELETE /api/carts/{cartId}/items/{productId}
     */
    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartDTO> removeItemFromCart(@PathVariable Long cartId,
                                                       @PathVariable Long productId) {
        try {
            CartDTO cart = cartService.removeItemFromCart(cartId, productId);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Vider le panier (supprimer tous les items)
     * DELETE /api/carts/{cartId}/items
     */
    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<CartDTO> clearCart(@PathVariable Long cartId) {
        try {
            CartDTO cart = cartService.clearCart(cartId);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Supprimer un panier
     * DELETE /api/carts/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        try {
            cartService.deleteCart(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
