package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.CategoryDTO;
import com.ecommerce.catalog.model.Category;
import com.ecommerce.catalog.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * Créer une nouvelle catégorie
     */
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        category.setDescription(categoryDTO.getDescription());

        // Si un parent est spécifié, l'associer
        if (categoryDTO.getParentCategoryId() != null) {
            Category parent = categoryRepository.findById(categoryDTO.getParentCategoryId())
                    .orElseThrow(() -> new RuntimeException("Catégorie parente non trouvée avec l'ID: " + categoryDTO.getParentCategoryId()));
            category.setParentCategory(parent);
        }

        Category savedCategory = categoryRepository.save(category);
        return convertToDTO(savedCategory);
    }

    /**
     * Récupérer toutes les catégories
     */
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer toutes les catégories racines (sans parent)
     */
    public List<CategoryDTO> getRootCategories() {
        return categoryRepository.findByParentCategoryIsNull().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer une catégorie par son ID
     */
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + id));
        return convertToDTO(category);
    }

    /**
     * Mettre à jour une catégorie
     */
    public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + id));

        category.setName(categoryDTO.getName());
        category.setDescription(categoryDTO.getDescription());

        // Gérer le changement de parent si nécessaire
        if (categoryDTO.getParentCategoryId() != null) {
            if (category.getParentCategory() == null || 
                !category.getParentCategory().getId().equals(categoryDTO.getParentCategoryId())) {
                Category parent = categoryRepository.findById(categoryDTO.getParentCategoryId())
                        .orElseThrow(() -> new RuntimeException("Catégorie parente non trouvée avec l'ID: " + categoryDTO.getParentCategoryId()));
                
                // Vérifier qu'on ne crée pas de cycle
                if (isDescendant(parent, id)) {
                    throw new RuntimeException("Impossible de définir cette catégorie comme parente car cela créerait un cycle");
                }
                
                category.setParentCategory(parent);
            }
        } else {
            category.setParentCategory(null);
        }

        Category updatedCategory = categoryRepository.save(category);
        return convertToDTO(updatedCategory);
    }

    /**
     * Supprimer une catégorie
     */
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + id));
        
        // Détacher les produits de cette catégorie
        category.getProducts().clear();
        
        // Déplacer les sous-catégories au niveau parent ou les rendre racines
        for (Category subCategory : category.getSubCategories()) {
            subCategory.setParentCategory(category.getParentCategory());
        }
        
        categoryRepository.delete(category);
    }

    /**
     * Lier un produit à une catégorie
     */
    public void linkProductToCategory(Long categoryId, Long productId) {
        // Cette méthode sera implémentée dans le ProductService pour éviter les dépendances circulaires
        // Pour l'instant, on la laisse vide ou on peut l'implémenter via le ProductService
    }

    /**
     * Délier un produit d'une catégorie
     */
    public void unlinkProductFromCategory(Long categoryId, Long productId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + categoryId));
        
        category.getProducts().removeIf(product -> product.getId().equals(productId));
        categoryRepository.save(category);
    }

    /**
     * Vérifier si une catégorie est un descendant d'une autre
     */
    private boolean isDescendant(Category category, Long ancestorId) {
        if (category.getId().equals(ancestorId)) {
            return true;
        }
        if (category.getParentCategory() == null) {
            return false;
        }
        return isDescendant(category.getParentCategory(), ancestorId);
    }

    /**
     * Convertir une entité Category en DTO
     */
    private CategoryDTO convertToDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        if (category.getParentCategory() != null) {
            dto.setParentCategoryId(category.getParentCategory().getId());
        }
        return dto;
    }
}
