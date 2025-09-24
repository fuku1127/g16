package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;
import model.Goods;

/**
 * Servlet implementation class CartDeleteServlet
 */
@WebServlet(asyncSupported = true, urlPatterns = { "/CartDeleteServlet" })
public class CartDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String idParam = request.getParameter("id");
		int id = Integer.parseInt(idParam);
		
		HttpSession session = request.getSession();
		List<Cart> cartlist = (List<Cart>) session.getAttribute("cartlist");
		
		if (cartlist != null) {
			for (int i = 0; i < cartlist.size(); i++) {
				Cart cart = cartlist.get(i);
				Goods goods = cart.getGoods();
				
				if (goods.getId() == id) {
					cartlist.remove(i);
				}
			}
			
			session.setAttribute("cartlist", cartlist);
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/cart.jsp");
		dispatcher.forward(request, response);
	}

}
