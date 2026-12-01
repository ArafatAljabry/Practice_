package SpringBootEcom.service;

import SpringBootEcom.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{
    private List<Category> category = new ArrayList<>();


    @Override
    public List<Category> getAllCategories() {
        return category;
    }

    @Override
    public void createCategory(Category category) {
        this.category.add(category);
    }
}
