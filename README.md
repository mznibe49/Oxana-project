# Service de Gestion de Catalogue de Produits

Application Spring Boot pour la gestion d'un catalogue de produits avec une structure hiérarchique de catégories.

## Fonctionnalités

### Catégories
- ✅ Créer une catégorie
- ✅ Modifier une catégorie
- ✅ Supprimer une catégorie
- ✅ Récupérer toutes les catégories
- ✅ Récupérer les catégories racines
- ✅ Structure hiérarchique (catégories et sous-catégories)

### Produits
- ✅ Créer un produit
- ✅ Modifier un produit
- ✅ Supprimer un produit
- ✅ Récupérer tous les produits
- ✅ Récupérer les produits d'une catégorie

### Liaisons
- ✅ Lier un produit à une catégorie
- ✅ Délier un produit d'une catégorie

### Panier d'achat
- ✅ Créer un panier
- ✅ Ajouter des produits au panier
- ✅ Modifier la quantité d'un produit dans le panier
- ✅ Supprimer un produit du panier
- ✅ Vider le panier
- ✅ Visualiser le montant total du panier

## Technologies utilisées

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (base de données en mémoire)
- Maven

## Structure du projet

```
src/
├── main/
│   ├── java/com/ecommerce/catalog/
│   │   ├── CatalogApplication.java
│   │   ├── controller/
│   │   │   ├── CategoryController.java
│   │   │   ├── ProductController.java
│   │   │   └── CartController.java
│   │   ├── dto/
│   │   │   ├── CategoryDTO.java
│   │   │   ├── ProductDTO.java
│   │   │   ├── CartDTO.java
│   │   │   ├── CartItemDTO.java
│   │   │   └── AddItemToCartDTO.java
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── model/
│   │   │   ├── Category.java
│   │   │   ├── Product.java
│   │   │   ├── Cart.java
│   │   │   └── CartItem.java
│   │   ├── repository/
│   │   │   ├── CategoryRepository.java
│   │   │   ├── ProductRepository.java
│   │   │   ├── CartRepository.java
│   │   │   └── CartItemRepository.java
│   │   └── service/
│   │       ├── CategoryService.java
│   │       ├── ProductService.java
│   │       └── CartService.java
│   └── resources/
│       └── application.properties
```

## Installation et exécution

### Prérequis
- Java 17 ou supérieur
- Maven 3.6 ou supérieur

### Compilation et exécution

```bash
# Compiler le projet
mvn clean install

# Lancer l'application
mvn spring-boot:run
```

L'application sera accessible sur `http://localhost:8080`

## API REST

### Catégories

#### Créer une catégorie
```http
POST /api/categories
Content-Type: application/json

{
  "name": "Électronique",
  "description": "Catégorie pour les produits électroniques",
  "parentCategoryId": null
}
```

#### Récupérer toutes les catégories
```http
GET /api/categories
```

#### Récupérer les catégories racines
```http
GET /api/categories/roots
```

#### Récupérer une catégorie par ID
```http
GET /api/categories/{id}
```

#### Modifier une catégorie
```http
PUT /api/categories/{id}
Content-Type: application/json

{
  "name": "Électronique",
  "description": "Description mise à jour",
  "parentCategoryId": null
}
```

#### Supprimer une catégorie
```http
DELETE /api/categories/{id}
```

#### Délier un produit d'une catégorie
```http
DELETE /api/categories/{categoryId}/products/{productId}
```

### Produits

#### Créer un produit
```http
POST /api/products
Content-Type: application/json

{
  "name": "Smartphone",
  "price": 599.99,
  "stockQuantity": 50
}
```

#### Récupérer tous les produits
```http
GET /api/products
```

#### Récupérer un produit par ID
```http
GET /api/products/{id}
```

#### Récupérer les produits d'une catégorie
```http
GET /api/products/category/{categoryId}
```

#### Modifier un produit
```http
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "Smartphone",
  "price": 549.99,
  "stockQuantity": 45
}
```

#### Supprimer un produit
```http
DELETE /api/products/{id}
```

#### Lier un produit à une catégorie
```http
POST /api/products/{productId}/categories/{categoryId}
```

#### Délier un produit d'une catégorie
```http
DELETE /api/products/{productId}/categories/{categoryId}
```

### Panier d'achat

#### Créer un panier
```http
POST /api/carts
```

#### Récupérer tous les paniers
```http
GET /api/carts
```

#### Récupérer un panier par ID
```http
GET /api/carts/{id}
```

#### Récupérer le total d'un panier
```http
GET /api/carts/{id}/total
```

#### Ajouter un produit au panier
```http
POST /api/carts/{cartId}/items
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

#### Modifier la quantité d'un produit dans le panier
```http
PUT /api/carts/{cartId}/items/{productId}?quantity=3
```

#### Supprimer un produit du panier
```http
DELETE /api/carts/{cartId}/items/{productId}
```

#### Vider le panier
```http
DELETE /api/carts/{cartId}/items
```

#### Supprimer un panier
```http
DELETE /api/carts/{id}
```

## Base de données H2

La console H2 est accessible à l'adresse : `http://localhost:8080/h2-console`

- URL JDBC: `jdbc:h2:mem:catalogdb`
- Username: `sa`
- Password: (vide)

## Modèle de données

### Category
- `id` (Long) - Identifiant unique
- `name` (String) - Nom de la catégorie (obligatoire)
- `description` (String) - Description de la catégorie
- `parentCategory` (Category) - Catégorie parente (optionnel)
- `subCategories` (List<Category>) - Sous-catégories
- `products` (List<Product>) - Produits associés

### Product
- `id` (Long) - Identifiant unique
- `name` (String) - Nom du produit (obligatoire)
- `price` (BigDecimal) - Prix du produit (obligatoire, positif)
- `stockQuantity` (Integer) - Quantité en stock (obligatoire, positive)
- `categories` (List<Category>) - Catégories associées

### Cart
- `id` (Long) - Identifiant unique
- `createdAt` (LocalDateTime) - Date de création
- `updatedAt` (LocalDateTime) - Date de dernière modification
- `items` (List<CartItem>) - Articles du panier

### CartItem
- `id` (Long) - Identifiant unique
- `cart` (Cart) - Panier auquel appartient l'article
- `product` (Product) - Produit
- `quantity` (Integer) - Quantité (obligatoire, positive)
- `subtotal` (BigDecimal) - Sous-total calculé (prix × quantité)

## Exemple d'utilisation

### Catalogue
1. Créer une catégorie racine "Électronique"
2. Créer une sous-catégorie "Smartphones" sous "Électronique"
3. Créer un produit "iPhone 15"
4. Lier le produit "iPhone 15" à la catégorie "Smartphones"

### Panier
1. Créer un panier
2. Ajouter 2 unités du produit "iPhone 15" au panier
3. Ajouter 1 unité d'un autre produit au panier
4. Modifier la quantité de "iPhone 15" à 3 unités
5. Consulter le total du panier

## Notes

- La base de données H2 est en mémoire, les données seront perdues au redémarrage
- Pour une utilisation en production, il faudrait configurer une base de données persistante (PostgreSQL, MySQL, etc.)
- Les validations sont effectuées au niveau des DTOs et des entités
