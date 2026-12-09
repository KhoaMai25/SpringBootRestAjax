package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    List<Product> findAll();

    Page<Product> findAll(Pageable pageable);

    Optional<Product> findById(Long id);

    Optional<Product> findByProductName(String name);

    <S extends Product> S save(S entity);

    long count();

    void deleteById(Long id);

    void delete(Product entity);

    List<Product> findByProductNameContaining(String name);

    List<Product> findByCategoryId(Long categoryId);
}
