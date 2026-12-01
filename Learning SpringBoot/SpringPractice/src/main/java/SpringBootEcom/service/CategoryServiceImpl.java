package SpringBootEcom.service;

import SpringBootEcom.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{
    private List<Category> category = new ArrayList<>();
    private Long nextId = 0L;

    @Override
    public List<Category> getAllCategories() {
        return category;
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryId(++nextId);
        this.category.add(category);
    }

    @Override
    public String deleteCategory(Long categoryID) {

        Category cat = category.stream()
                .filter(c -> c.getCategoryId().equals(categoryID))
                .findFirst().orElse(null);

        if(cat == null)
            return "Category not found";

        category.remove(cat);
        return "Deleted " + cat.getCategoryName() + " with id: " + cat.getCategoryId();

    }
}
