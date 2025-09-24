package model;

import dao.UsersDAO;
import jakarta.servlet.http.HttpSession;

public class AuthLogic {
	public User login(String email, String pass) {
//		 if ("yusuke.minato@miyabilink.jp".equals(email) && "1234".equals(pass)) {
//	            return new User(1, email, pass, "湊 雄輔");
//	        }
		UsersDAO dao = new UsersDAO();
		
		 return dao.findByLogin(email, pass);
	}
	
	public void logout(HttpSession session) {
		if (isLoggedIn(session)) {
			session.removeAttribute("loginUser");
		}
	}
	
	public boolean isLoggedIn(HttpSession session) {
		return session.getAttribute("loginUser") != null;
	}
}
