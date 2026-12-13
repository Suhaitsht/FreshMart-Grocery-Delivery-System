
package service;

import enums.K2636164_ProductCategory;
import enums.K2636164_StockStatus;

import model.K2636164_Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class K2636164_ProductService {

    // ==============================
    // Attribute
    // ==============================

    private final Map<String, K2636164_Product>
            products;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_ProductService() {

        this.products = new LinkedHashMap<>();
    }

    // ==============================
    // Add Product
    // ==============================

    public boolean addProduct(
            K2636164_Product product) {

        if (product == null) {

            return false;
        }

        String productId =
                product.getProductId();

        if (products.containsKey(productId)) {

            return false;
        }

        products.put(productId, product);

        return true;
    }

    // ==============================
    // Update Product
    // ==============================

    public boolean updateProduct(
            K2636164_Product product) {

        if (product == null) {

            return false;
        }

        K2636164_Product existingProduct =
                products.get(product.getProductId());

        if (existingProduct == null) {

            return false;
        }

        existingProduct.updateDetails(
                product.getProductName(),
                product.getCategory(),
                product.getUnitPrice());

        existingProduct.updateStock(
                product.getStockQuantity());

        existingProduct.setStockStatus(
                product.getStockStatus());

        return true;
    }

    // ==============================
    // Remove Product
    // ==============================

    public boolean removeProduct(
            String productId) {

        if (productId == null ||
                productId.isBlank()) {

            return false;
        }

        return products.remove(productId) != null;
    }

    // ==============================
    // Search Product by ID
    // ==============================

    public K2636164_Product searchProductById(
            String productId) {

        if (productId == null ||
                productId.isBlank()) {

            return null;
        }

        return products.get(productId);
    }

    // ==============================
    // Search Products by Name
    // ==============================

    public List<K2636164_Product>
    searchProductsByName(String name) {

        List<K2636164_Product> results =
                new ArrayList<>();

        if (name == null || name.isBlank()) {

            return results;
        }

        String keyword =
                name.trim()
                        .toLowerCase(Locale.ROOT);

        for (K2636164_Product product
                : products.values()) {

            if (product.getProductName()
                    .toLowerCase(Locale.ROOT)
                    .contains(keyword)) {

                results.add(product);
            }
        }

        return results;
    }

    // ==============================
    // Get Products by Category
    // ==============================

    public List<K2636164_Product>
    getProductsByCategory(
            K2636164_ProductCategory category) {

        List<K2636164_Product> results =
                new ArrayList<>();

        if (category == null) {

            return results;
        }

        for (K2636164_Product product
                : products.values()) {

            if (product.getCategory() == category) {

                results.add(product);
            }
        }

        return results;
    }

    // ==============================
    // Get All Products
    // ==============================

    public List<K2636164_Product>
    getAllProducts() {

        return new ArrayList<>(
                products.values());
    }

    // ==============================
    // Update Stock Quantity
    // ==============================

    public boolean updateStockQuantity(
            String productId,
            int quantity) {

        K2636164_Product product =
                searchProductById(productId);

        if (product == null || quantity < 0) {

            return false;
        }

        product.updateStock(quantity);

        return true;
    }

    // ==============================
    // Update Stock Status
    // ==============================

    public boolean updateStockStatus(
            String productId,
            K2636164_StockStatus status) {

        K2636164_Product product =
                searchProductById(productId);

        if (product == null || status == null) {

            return false;
        }

        if (product.getStockQuantity() == 0 &&
                status != K2636164_StockStatus.OUT_OF_STOCK) {

            return false;
        }

        product.setStockStatus(status);

        return true;
    }
}
