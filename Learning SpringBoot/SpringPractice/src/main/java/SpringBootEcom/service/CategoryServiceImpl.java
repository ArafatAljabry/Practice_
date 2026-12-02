package SpringBootEcom.service;

import SpringBootEcom.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));

        category.remove(cat);
        return "Deleted " + cat.getCategoryName() + " with id: " + cat.getCategoryId();

    }

    @Override
    public Category updateCategory(Category category, Long categoryID) {
        Optional<Category> optionalCategory = this.category.stream()
                .filter( c -> c.getCategoryId().equals(categoryID))
                .findFirst();

        if(optionalCategory.isPresent())
        {
            Category existingCategory = optionalCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return existingCategory;
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found");
        }
    }
}
