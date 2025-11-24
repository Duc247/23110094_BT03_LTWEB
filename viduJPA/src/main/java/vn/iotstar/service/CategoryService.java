package vn.iotstar.service;

import java.util.List;

import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;

public interface CategoryService {
	

	Category findById(int id);	
	void insert(Category category);
	void update(Category category);
	void delete(int id);
	Category findByName(String Name);
	List<Category> findAll();
	
	 List<Category> getCategoriesByRole(User user);
	

}
