package SpringBootEcom.service;

import SpringBootEcom.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CategoryService {
    List<Category> getAllCategories();
    void createCategory(Category category);
    //boolean deleteCategory(Category category);
}
