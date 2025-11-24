package vn.iotstar.reponsitory;
import java.util.List;

import vn.iotstar.entity.User;




public interface UserRepository {

	List<User> findAll();

	void insert(User user);

	void update(User user);

	void delete(User user);

	User findById(int id);

	List<User> findByCategoryId(int categoryId);

	List<User> findByFullname(String fullname);

	int count();
	boolean existsUsername(String username);
	boolean existsEmail(String email);
	boolean existsPhone(String phone);
    User findByEmail(String email);
    boolean resetMatKhau(String username, String password);


}