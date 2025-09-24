package model;

import dao.UsersDAO;

public class RegisterUserLogic {
	public boolean execute(User user) {
		UsersDAO dao = new UsersDAO();
		
		User result = dao.create(user.getEmail(), user.getPass(), user.getName());
		
		return result != null;
	}
}
