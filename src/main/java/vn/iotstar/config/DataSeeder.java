package vn.iotstar.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

import java.util.Date;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedRestAjaxData(CategoryRepository categoryRepository, ProductRepository productRepository) {
        return args -> {
            if (categoryRepository.count() == 0) {
                Category laptop = new Category();
                laptop.setCategoryName("Laptop & MacBook");
                laptop.setIcon("laptop.jpg");
                laptop = categoryRepository.save(laptop);

                Category phone = new Category();
                phone.setCategoryName("Điện thoại Smartphone");
                phone.setIcon("phone.jpg");
                phone = categoryRepository.save(phone);

                Category audio = new Category();
                audio.setCategoryName("Âm thanh & Phụ kiện");
                audio.setIcon("audio.jpg");
                audio = categoryRepository.save(audio);

                Product p1 = new Product();
                p1.setProductName("MacBook Pro 14 M3 Pro");
                p1.setQuantity(12);
                p1.setUnitPrice(49990000);
                p1.setDiscount(5.0);
                p1.setImages("laptop.jpg");
                p1.setDescription("Apple M3 Pro 18GB RAM 512GB SSD Liquid Retina XDR");
                p1.setCreateDate(new Date());
                p1.setStatus((short) 1);
                p1.setCategory(laptop);
                productRepository.save(p1);

                Product p2 = new Product();
                p2.setProductName("iPhone 16 Pro Max 256GB");
                p2.setQuantity(25);
                p2.setUnitPrice(33990000);
                p2.setDiscount(3.0);
                p2.setImages("phone.jpg");
                p2.setDescription("Chip A18 Pro, khung Titan, màn hình 6.9 inch 120Hz");
                p2.setCreateDate(new Date());
                p2.setStatus((short) 1);
                p2.setCategory(phone);
                productRepository.save(p2);

                Product p3 = new Product();
                p3.setProductName("Tai nghe Sony WH-1000XM5");
                p3.setQuantity(40);
                p3.setUnitPrice(7490000);
                p3.setDiscount(10.0);
                p3.setImages("audio.jpg");
                p3.setDescription("Chống ồn chủ động ANC, pin 30 giờ, Hi-Res Audio");
                p3.setCreateDate(new Date());
                p3.setStatus((short) 1);
                p3.setCategory(audio);
                productRepository.save(p3);
            }
        };
    }
}
