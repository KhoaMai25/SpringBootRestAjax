package vn.iotstar;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SpringBootRestAjaxApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void swagger3ApiDocsAndAjaxPagesLoadCleanly() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi").exists())
                .andExpect(jsonPath("$.paths['/api/category']").exists())
                .andExpect(jsonPath("$.paths['/api/product']").exists());

        mockMvc.perform(get("/admin/categories")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/products")).andExpect(status().isOk());
    }

    @Test
    void categoryAndProductRestApiCrudWorks() throws Exception {
        String cateName = "Phụ kiện Test " + System.currentTimeMillis();
        MockMultipartFile icon = new MockMultipartFile("icon", "icon.png", "image/png", new byte[]{1, 2, 3, 4});

        // 1. Add Category via REST API
        mockMvc.perform(multipart("/api/category/addCategory")
                        .file(icon)
                        .param("categoryName", cateName))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value(cateName));

        Category savedCate = categoryRepository.findByCategoryName(cateName).orElseThrow();

        // 2. Get Category by ID
        mockMvc.perform(post("/api/category/getCategory")
                        .param("id", String.valueOf(savedCate.getCategoryId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.body.categoryName").value(cateName));

        // 3. Add Product via REST API
        String prodName = "Bàn phím cơ Test " + System.currentTimeMillis();
        mockMvc.perform(multipart("/api/product/addProduct")
                        .param("productName", prodName)
                        .param("unitPrice", "1990000")
                        .param("discount", "5")
                        .param("quantity", "10")
                        .param("description", "Bàn phím cơ không dây")
                        .param("categoryId", String.valueOf(savedCate.getCategoryId()))
                        .param("status", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.productName").value(prodName));

        Product savedProd = productRepository.findByProductName(prodName).orElseThrow();

        // 4. Delete Product then Category via REST API
        mockMvc.perform(delete("/api/product/deleteProduct")
                        .param("productId", String.valueOf(savedProd.getProductId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(delete("/api/category/deleteCategory")
                        .param("categoryId", String.valueOf(savedCate.getCategoryId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        assertThat(categoryRepository.findById(savedCate.getCategoryId())).isEmpty();
    }
}
