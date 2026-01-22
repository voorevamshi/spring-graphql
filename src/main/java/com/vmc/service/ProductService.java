package com.vmc.service;

import com.vmc.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ProductService {

    private static List<Product> products = null;

    static {
        products = getHardCodedProducts();
    }

    public List<Product> getProducts() {
        return getHardCodedProducts();
    }

    private static List<Product> getHardCodedProducts() {
        products = Stream.of(
                new Product(1, "Laptop", "Electronics", 74999.99f, 50),
                new Product(2, "Smartphone", "Electronics", 39999.99f, 100),
                new Product(3, "Office Chair", "Furniture", 7999.99f, 200),
                new Product(4, "Notebook", "Stationery", 99.99f, 500),
                new Product(5, "Desk Lamp", "Furniture", 1999.99f, 150),
                new Product(6, "Water Bottle", "Accessories", 499.99f, 300)
        ).collect(Collectors.toList());
        return products;
    }

    public List<Product> getProductsByCategory(String category) {

        return getHardCodedProductsByCategory(category);
    }

    private List<Product> getHardCodedProductsByCategory(String category) {
        return getHardCodedProducts().stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    //sales team : update the stock of a product in (IS)
    public Product updateStock(int id, int stock) {

        Product existingProduct = Optional.ofNullable(getProductsById(id))
                .orElseThrow(() -> new RuntimeException("product not found with id " + id));

        existingProduct.setStock(stock);
        updateProduct(existingProduct);
        return existingProduct;
    }

    private Product getProductsById(int id) {
        return products.stream().filter(product -> product.getId() == id).findFirst().orElse(null);
    }

    public Product updateProduct(Product updatedProduct) {
        for (Product product : products) {
            if (product.getId() == updatedProduct.getId()) {
                product.setName(updatedProduct.getName());
                product.setCategory(updatedProduct.getCategory());
                product.setPrice(updatedProduct.getPrice());
                product.setStock(updatedProduct.getStock());
                return product;
            }
        }
        throw new RuntimeException("Product not found with id " + updatedProduct.getId());
    }

    /*warehouse : receive new shipment
    public Product receiveNewShipment(int id, int quantity){

        Product existingProduct= repository.findById(id)
                .orElseThrow(()-> new RuntimeException("product not found with id "+id));

       existingProduct.setStock(existingProduct.getStock()+quantity);
        return repository.save(existingProduct);
    }*/
}
