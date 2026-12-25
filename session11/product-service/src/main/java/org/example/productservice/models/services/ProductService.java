package org.example.productservice.models.services;

import org.example.productservice.models.dto.req.ProductReq;
import org.example.productservice.models.entities.Product;

public interface ProductService {

    // lấy và lưu
    Product findById(Long id);

    // cập nhật
    Product updateProduct(Product product);

    // xóa
    void deleteProduct(Long id);

    // mua sản phẩm
    void buyProduct(Long id);


}
