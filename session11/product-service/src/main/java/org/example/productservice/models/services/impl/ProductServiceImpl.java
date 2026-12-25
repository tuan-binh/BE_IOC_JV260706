package org.example.productservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.productservice.exceptions.HttpNotFoundException;
import org.example.productservice.models.entities.Product;
import org.example.productservice.models.repositories.ProductRepository;
import org.example.productservice.models.services.ProductService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final RedissonClient redissonClient;

    /*
        @Cachable - sẽ sử dụng cho lưu và lấy
        @CachePut - sẽ sử dụng cho cập nhật dữ liệu vào redis
        @CacheEvict - sẽ sử dụng cho xóa dữ liệu ở redis
    */

    // Lấy và lưu vào redis
    @Override
    @Cacheable(
            value = "products",
            key = "#id"
    )
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new HttpNotFoundException("Product not found with id = " + id));
    }

    // cập nhật dữ liệu vào db và redis

    // trong redis nó sẽ lưu key product::42
    @Override
    @CachePut(
            value = "products",
            key = "#product.id"
    )
    public Product updateProduct(Product product) {
        // tìm ra đối tượng
        Product productUpdate = productRepository.findById(product.getId()).orElseThrow(() -> new HttpNotFoundException("Product not found with id = " + product.getId()));

        System.out.println(productUpdate.getId());
        // cập nhật dữ liệu từng trường
        productUpdate.setName(product.getName());
        productUpdate.setPrice(product.getPrice());
        productUpdate.setStock(product.getStock());

        // lưu vào db
        return productRepository.save(productUpdate);
    }

    // Xóa dữ liệu cả db và redis
    @Override
    @CacheEvict(
            value = "products",
            key = "#id"
//            allEntries = true // trường hợp sử dụng là xóa tất cả các dữ liệu trong redis
    )
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public void buyProduct(Long id) {

        // 1. Tạo được khóa
        RLock lock = redissonClient.getLock("lock:product:" + id);

        try {
            boolean isLocked = lock.tryLock(
                    10,
                    30,
                    TimeUnit.SECONDS
            );

            if (isLocked) {
                // trường hợp lấy được khóa rồi thì thực hiện đi
                // thực hiện logic mua hàng

                // Thực hiện tìm ra sản phẩm
                Product product = productRepository.findById(id)
                        .orElseThrow(() -> new HttpNotFoundException("Product not found with id = " + id));
                // Trừ số lượng stock
                if (product.getStock() == 0) {
                    System.err.println("Sản phẩm đã hết hàng");
                } else {
                    product.setStock(product.getStock() - 1);
                    // lưu vào db
                    productRepository.save(product);
                }

            } else {
                System.err.println("Hệ thống đang bận, vui lòng chờ trong giây lát");
            }

        } catch (InterruptedException e) {
            // Khởi động lại và phải chờ
            Thread.currentThread().interrupt();
        } finally {
            if(lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }

    }
}
