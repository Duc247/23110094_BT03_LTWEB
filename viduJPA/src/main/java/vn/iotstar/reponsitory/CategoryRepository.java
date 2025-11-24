package vn.iotstar.reponsitory;

import java.util.List;
import vn.iotstar.entity.Category;

public interface CategoryRepository {
	
	Category findById(int id);
	
	void insert(Category category);
	
	void update(Category category);
	
	void delete(int id);
	
	Category findByName(String name);
	
	List<Category> findAll();
	List<Category> findByUser(int userId);

}
