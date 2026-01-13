package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.AddItemToCartDTO;
import com.ecommerce.catalog.dto.CartDTO;
import com.ecommerce.catalog.dto.CartItemDTO;
import com.ecommerce.catalog.model.Cart;
import com.ecommerce.catalog.model.CartItem;
import com.ecommerce.catalog.model.Product;
import com.ecommerce.catalog.repository.CartItemRepository;
import com.ecommerce.catalog.repository.CartRepository;
import com.ecommerce.catalog.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    /**
     * Créer un nouveau panier
     */
    public CartDTO createCart() {
        Cart cart = new Cart();
        Cart savedCart = cartRepository.save(cart);
        return convertToDTO(savedCart);
    }

    /**
     * Récupérer un panier par son ID
     */
    public CartDTO getCartById(Long id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + id));
        return convertToDTO(cart);
    }

    /**
     * Ajouter un produit au panier
     * Si le produit existe déjà dans le panier, la quantité est augmentée
     */
    public CartDTO addItemToCart(Long cartId, AddItemToCartDTO addItemDTO) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + cartId));

        Product product = productRepository.findById(addItemDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + addItemDTO.getProductId()));

        // Vérifier le stock disponible
        if (addItemDTO.getQuantity() > product.getStockQuantity()) {
            throw new RuntimeException("Stock insuffisant. Stock disponible: " + product.getStockQuantity());
        }

        // Vérifier si le produit existe déjà dans le panier
        CartItem existingItem = cartItemRepository.findByCartIdAndProductId(cartId, addItemDTO.getProductId())
                .orElse(null);

        if (existingItem != null) {
            // Si le produit existe déjà, augmenter la quantité
            int newQuantity = existingItem.getQuantity() + addItemDTO.getQuantity();
            
            // Vérifier le stock total (quantité existante + nouvelle quantité)
            if (newQuantity > product.getStockQuantity()) {
                throw new RuntimeException("Stock insuffisant. Quantité demandée: " + newQuantity + 
                                         ", Stock disponible: " + product.getStockQuantity());
            }
            
            existingItem.setQuantity(newQuantity);
            cartItemRepository.save(existingItem);
        } else {
            // Si le produit n'existe pas, créer un nouvel item
            CartItem newItem = new CartItem(product, addItemDTO.getQuantity());
            cart.addItem(newItem);
            cartRepository.save(cart);
        }

        return convertToDTO(cart);
    }

    /**
     * Modifier la quantité d'un produit dans le panier
     */
    public CartDTO updateItemQuantity(Long cartId, Long productId, Integer newQuantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + cartId));

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé dans le panier"));

        Product product = item.getProduct();

        // Vérifier le stock disponible
        if (newQuantity > product.getStockQuantity()) {
            throw new RuntimeException("Stock insuffisant. Stock disponible: " + product.getStockQuantity());
        }

        if (newQuantity <= 0) {
            throw new RuntimeException("La quantité doit être positive");
        }

        item.setQuantity(newQuantity);
        cartItemRepository.save(item);

        return convertToDTO(cart);
    }

    /**
     * Supprimer un produit du panier
     */
    public CartDTO removeItemFromCart(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + cartId));

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé dans le panier"));

        cart.removeItem(item);
        cartItemRepository.delete(item);
        cartRepository.save(cart);

        return convertToDTO(cart);
    }

    /**
     * Supprimer tous les items du panier
     */
    public CartDTO clearCart(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + cartId));

        cart.getItems().clear();
        cartItemRepository.deleteByCartId(cartId);
        cartRepository.save(cart);

        return convertToDTO(cart);
    }

    /**
     * Récupérer le total du panier
     */
    public java.math.BigDecimal getCartTotal(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + cartId));
        return cart.calculateTotal();
    }

    /**
     * Récupérer tous les paniers
     */
    public List<CartDTO> getAllCarts() {
        return cartRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Supprimer un panier
     */
    public void deleteCart(Long id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec l'ID: " + id));
        cartRepository.delete(cart);
    }

    /**
     * Convertir une entité Cart en DTO
     */
    private CartDTO convertToDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        dto.setCreatedAt(cart.getCreatedAt());
        dto.setUpdatedAt(cart.getUpdatedAt());
        
        // Convertir les items
        List<CartItemDTO> itemDTOs = cart.getItems().stream()
                .map(this::convertItemToDTO)
                .collect(Collectors.toList());
        dto.setItems(itemDTOs);
        
        // Calculer le total
        dto.setTotal(cart.calculateTotal());
        
        return dto;
    }

    /**
     * Convertir une entité CartItem en DTO
     */
    private CartItemDTO convertItemToDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(item.getId());
        dto.setProductId(item.getProduct().getId());
        dto.setProductName(item.getProduct().getName());
        dto.setProductPrice(item.getProduct().getPrice());
        dto.setQuantity(item.getQuantity());
        dto.setSubtotal(item.getSubtotal());
        return dto;
    }
}
