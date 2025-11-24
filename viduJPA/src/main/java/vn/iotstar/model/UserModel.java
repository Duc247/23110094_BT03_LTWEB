package vn.iotstar.model;


import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserModel {
	
	private String phone;
	private int roleid;
    private int id;
    private String images;
    private String password;
    private String username;
    private LocalDateTime createDate;
    private String email;
    private String fullname;
    private List<CategoryModel> categories;
}