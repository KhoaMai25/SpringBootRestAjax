package vn.iotstar;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import vn.iotstar.entity.Category;
import vn.iotstar.repository.CategoryRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CategoryApiSwaggerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void swagger3OpenApiDocsExposeCategoryEndpoints() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi").exists())
                .andExpect(jsonPath("$.paths['/api/category']").exists())
                .andExpect(jsonPath("$.paths['/api/category/addCategory']").exists());
    }

    @Test
    void categoryRestApiCrudWorks() throws Exception {
        String cateName = "Category Muc 2 Test " + System.currentTimeMillis();
        MockMultipartFile icon = new MockMultipartFile("icon", "icon.png", "image/png", new byte[]{1, 2, 3, 4});

        mockMvc.perform(multipart("/api/category/addCategory")
                        .file(icon)
                        .param("categoryName", cateName))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value(cateName));

        Category saved = categoryRepository.findByCategoryName(cateName).orElseThrow();

        mockMvc.perform(post("/api/category/getCategory")
                        .param("id", String.valueOf(saved.getCategoryId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value(cateName));

        mockMvc.perform(delete("/api/category/deleteCategory")
                        .param("categoryId", String.valueOf(saved.getCategoryId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        assertThat(categoryRepository.findById(saved.getCategoryId())).isEmpty();
    }
}
