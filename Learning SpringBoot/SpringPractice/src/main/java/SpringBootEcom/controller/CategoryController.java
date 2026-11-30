package SpringBootEcom.controller;

import SpringBootEcom.model.Category;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {

    private List<Category> category = new ArrayList<>();

    @GetMapping("/api/public/categories")
    public List<Category> getAllCategories() {
        return category;
    }

    @PostMapping("/api/public/categories")
    public String createCategory(@RequestBody Category category) {
        this.category.add(category);
        return "Category created successfully";
    }

    @DeleteMapping("/api/public/categories/{id}")
    public String deleteCategory(@PathVariable Long id) {
        boolean removed = this.category.removeIf(c -> c.getCategoryId() == id);
        return removed ? "Category deleted successfully" : "Category not found";
    }
}
