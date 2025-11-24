package vn.iotstar.service.Impl;

import java.util.List;

import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;
import vn.iotstar.reponsitory.CategoryRepository;
import vn.iotstar.reponsitory.impl.CategoryRepositoryImpl;
import vn.iotstar.service.CategoryService;

public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository ca = new CategoryRepositoryImpl();

    @Override
    public Category findById(int id) {
        return ca.findById(id);
    }

    @Override
    public void insert(Category category) {
        ca.insert(category);
    }

    @Override
    public void update(Category category) {
        ca.update(category);
    }

    @Override
    public void delete(int id) {
        ca.delete(id);
    }

    @Override
    public List<Category> findAll() {
        return ca.findAll();
    }

    @Override
    public Category findByName(String name) {
        return ca.findByName(name);
    }

    @Override
    public List<Category> getCategoriesByRole(User user) {
        int role = user.getRoleid();

        if (role == 2) { // MANAGER
            return ca.findByUser(user.getId());
        }

        return ca.findAll(); // USER + ADMIN
    }
}
