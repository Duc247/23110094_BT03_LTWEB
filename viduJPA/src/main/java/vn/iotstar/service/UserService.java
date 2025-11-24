package vn.iotstar.service;

import java.util.List;

import vn.iotstar.entity.User;

public interface UserService {

	List<User> findAll();
	User login(String username, String password);
boolean checkExistUsername(String username);
	
	boolean checkExistEmail(String email);
	
	boolean checkExistPhone(String phone);
	
    User findByEmail(String email);
    boolean resetMatKhau(String username, String password);
    boolean register(User user);

}