package vn.iotstar.service.Impl;

import java.util.List;


import vn.iotstar.entity.User;
import vn.iotstar.reponsitory.UserRepository;
import vn.iotstar.reponsitory.impl.UserRepositoryImpl;
import vn.iotstar.service.UserService;

public class UserServiceImpl implements UserService {
    UserRepository userRepo = new UserRepositoryImpl();

	@Override
	public List<User> findAll() {
		return null;
	}

	@Override
	public User login(String username, String password) {
		 List<User> users = userRepo.findAll();

		    for (User u : users) {
		        if (u.getUsername().equals(username) &&
		            u.getPassword().equals(password)) {
		            return u; 
		        }
		    }

		    return null; 
	}

	@Override
	public boolean checkExistUsername(String username) {
		return userRepo.existsUsername(username);
	}

	@Override
	public boolean checkExistEmail(String email) {
		return userRepo.existsEmail(email);

	}

	@Override
	public boolean checkExistPhone(String phone) {
		return userRepo.existsPhone(phone);

	}

	@Override
	public User findByEmail(String email) {
		return userRepo.findByEmail(email);

	}

	@Override
	public boolean resetMatKhau(String username, String password) {
		return userRepo.resetMatKhau(username, password);

	}

	@Override
	public boolean register(User user) {
		if (checkExistUsername(user.getUsername())) return false;
	    if (checkExistEmail(user.getEmail())) return false;
	    if (checkExistPhone(user.getPhone())) return false;

	    userRepo.insert(user);
	    return true;
	}
	
	

}
 
