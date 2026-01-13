# Guide de Test API - Commandes cURL

Ce document contient des exemples de commandes `curl` pour tester tous les endpoints de l'API.

**Base URL:** `http://localhost:8080`

---

## 📁 Catégories (`/api/categories`)

### 1. Créer une catégorie racine

```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Électronique",
    "description": "Catégorie pour les produits électroniques",
    "parentCategoryId": null
  }'
```

### 2. Créer une sous-catégorie

```bash
# Remplacez {parentId} par l'ID de la catégorie parente (ex: 1)
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Smartphones",
    "description": "Téléphones intelligents",
    "parentCategoryId": 1
  }'
```

### 3. Récupérer toutes les catégories

```bash
curl -X GET http://localhost:8080/api/categories
```

### 4. Récupérer les catégories racines

```bash
curl -X GET http://localhost:8080/api/categories/roots
```

### 5. Récupérer une catégorie par ID

```bash
# Remplacez {id} par l'ID de la catégorie (ex: 1)
curl -X GET http://localhost:8080/api/categories/1
```

### 6. Modifier une catégorie

```bash
# Remplacez {id} par l'ID de la catégorie (ex: 1)
curl -X PUT http://localhost:8080/api/categories/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Électronique",
    "description": "Description mise à jour",
    "parentCategoryId": null
  }'
```

### 7. Supprimer une catégorie

```bash
# Remplacez {id} par l'ID de la catégorie (ex: 1)
curl -X DELETE http://localhost:8080/api/categories/1
```

### 8. Délier un produit d'une catégorie

```bash
# Remplacez {categoryId} et {productId} par les IDs appropriés
curl -X DELETE http://localhost:8080/api/categories/1/products/1
```

---

## 📦 Produits (`/api/products`)

### 1. Créer un produit

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15 Pro",
    "price": 1299.99,
    "stockQuantity": 50
  }'
```

### 2. Créer un autre produit

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Samsung Galaxy S24",
    "price": 999.99,
    "stockQuantity": 30
  }'
```

### 3. Récupérer tous les produits

```bash
curl -X GET http://localhost:8080/api/products
```

### 4. Récupérer un produit par ID

```bash
# Remplacez {id} par l'ID du produit (ex: 1)
curl -X GET http://localhost:8080/api/products/1
```

### 5. Récupérer les produits d'une catégorie

```bash
# Remplacez {categoryId} par l'ID de la catégorie (ex: 1)
curl -X GET http://localhost:8080/api/products/category/1
```

### 6. Modifier un produit

```bash
# Remplacez {id} par l'ID du produit (ex: 1)
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15 Pro",
    "price": 1199.99,
    "stockQuantity": 45
  }'
```

### 7. Lier un produit à une catégorie

```bash
# Remplacez {productId} et {categoryId} par les IDs appropriés
curl -X POST http://localhost:8080/api/products/1/categories/1
```

### 8. Délier un produit d'une catégorie

```bash
# Remplacez {productId} et {categoryId} par les IDs appropriés
curl -X DELETE http://localhost:8080/api/products/1/categories/1
```

### 9. Supprimer un produit

```bash
# Remplacez {id} par l'ID du produit (ex: 1)
curl -X DELETE http://localhost:8080/api/products/1
```

---

## 🛒 Panier (`/api/carts`)

### 1. Créer un panier

```bash
curl -X POST http://localhost:8080/api/carts
```

**Réponse attendue:** Un JSON avec l'ID du panier créé (ex: `{"id": 1, ...}`)

### 2. Récupérer tous les paniers

```bash
curl -X GET http://localhost:8080/api/carts
```

### 3. Récupérer un panier par ID

```bash
# Remplacez {id} par l'ID du panier (ex: 1)
curl -X GET http://localhost:8080/api/carts/1
```

### 4. Ajouter un produit au panier

```bash
# Remplacez {cartId} par l'ID du panier (ex: 1)
# Remplacez {productId} par l'ID du produit (ex: 1)
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```

### 5. Ajouter un autre produit au panier

```bash
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 2,
    "quantity": 1
  }'
```

### 6. Modifier la quantité d'un produit dans le panier

```bash
# Remplacez {cartId} et {productId} par les IDs appropriés
# Remplacez {quantity} par la nouvelle quantité (ex: 3)
curl -X PUT "http://localhost:8080/api/carts/1/items/1?quantity=3"
```

### 7. Récupérer le total du panier

```bash
# Remplacez {id} par l'ID du panier (ex: 1)
curl -X GET http://localhost:8080/api/carts/1/total
```

### 8. Supprimer un produit du panier

```bash
# Remplacez {cartId} et {productId} par les IDs appropriés
curl -X DELETE http://localhost:8080/api/carts/1/items/1
```

### 9. Vider le panier (supprimer tous les items)

```bash
# Remplacez {cartId} par l'ID du panier (ex: 1)
curl -X DELETE http://localhost:8080/api/carts/1/items
```

### 10. Supprimer un panier

```bash
# Remplacez {id} par l'ID du panier (ex: 1)
curl -X DELETE http://localhost:8080/api/carts/1
```

---

## 🧪 Scénario de test complet

Voici un scénario complet pour tester toute l'application :

### Étape 1: Créer la structure de catégories

```bash
# Créer une catégorie racine
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Électronique", "description": "Produits électroniques", "parentCategoryId": null}'

# Notez l'ID retourné (ex: 1), puis créez une sous-catégorie
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Smartphones", "description": "Téléphones", "parentCategoryId": 1}'
```

### Étape 2: Créer des produits

```bash
# Créer le premier produit
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "iPhone 15 Pro", "price": 1299.99, "stockQuantity": 50}'

# Créer le deuxième produit
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Samsung Galaxy S24", "price": 999.99, "stockQuantity": 30}'
```

### Étape 3: Lier les produits aux catégories

```bash
# Lier le produit 1 à la catégorie 2 (Smartphones)
curl -X POST http://localhost:8080/api/products/1/categories/2

# Lier le produit 2 à la catégorie 2 (Smartphones)
curl -X POST http://localhost:8080/api/products/2/categories/2
```

### Étape 4: Créer et remplir un panier

```bash
# Créer un panier
curl -X POST http://localhost:8080/api/carts

# Notez l'ID du panier (ex: 1), puis ajoutez des produits
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 2}'

curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{"productId": 2, "quantity": 1}'
```

### Étape 5: Vérifier le panier

```bash
# Voir le contenu du panier
curl -X GET http://localhost:8080/api/carts/1

# Voir le total
curl -X GET http://localhost:8080/api/carts/1/total
```

### Étape 6: Modifier et nettoyer

```bash
# Modifier la quantité
curl -X PUT "http://localhost:8080/api/carts/1/items/1?quantity=3"

# Supprimer un produit du panier
curl -X DELETE http://localhost:8080/api/carts/1/items/2

# Vider le panier
curl -X DELETE http://localhost:8080/api/carts/1/items
```

---

## 📝 Notes importantes

1. **IDs dynamiques**: Les IDs retournés par l'API peuvent varier. Remplacez les IDs dans les exemples par ceux retournés par vos requêtes.

2. **Format JSON**: Assurez-vous que le JSON est bien formaté. Utilisez des guillemets doubles pour les clés et valeurs.

3. **Codes de réponse**:
   - `200 OK`: Succès
   - `201 Created`: Ressource créée
   - `204 No Content`: Succès sans contenu (suppression)
   - `400 Bad Request`: Erreur de validation
   - `404 Not Found`: Ressource non trouvée

4. **Vérification**: Pour voir les réponses de manière formatée, vous pouvez ajouter `| jq` à la fin des commandes curl (si jq est installé) :
   ```bash
   curl -X GET http://localhost:8080/api/products | jq
   ```

5. **Base de données**: Rappelez-vous que H2 est en mémoire, donc toutes les données seront perdues à l'arrêt de l'application.

---

## 🔍 Commandes utiles pour le débogage

### Voir les headers de réponse

```bash
curl -i -X GET http://localhost:8080/api/products
```

### Voir uniquement le code de statut

```bash
curl -o /dev/null -s -w "%{http_code}\n" -X GET http://localhost:8080/api/products
```

### Sauvegarder la réponse dans un fichier

```bash
curl -X GET http://localhost:8080/api/products -o response.json
```
