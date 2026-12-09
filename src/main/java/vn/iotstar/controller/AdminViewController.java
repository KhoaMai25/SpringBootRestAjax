package vn.iotstar.controller;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import vn.iotstar.service.IStorageService;

@Controller
public class AdminViewController {

    private final IStorageService storageService;

    public AdminViewController(IStorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping({"/", "/admin/categories"})
    public String categoryAjaxPage() {
        return "admin/category-ajax";
    }

    @GetMapping("/admin/products")
    public String productAjaxPage() {
        return "admin/product-ajax";
    }

    @GetMapping({"/admin/categories/images/{filename:.+}", "/admin/products/images/{filename:.+}"})
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = storageService.loadAsResource(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }
}
