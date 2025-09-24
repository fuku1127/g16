package servlet;

import java.io.IOException;
import java.util.ArrayList;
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
import model.ListLogic;

/**
 * Servlet implementation class CartAddServlet
 */
@WebServlet("/CartAddServlet")
public class CartAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String idParam = request.getParameter("id");
		
		if (idParam == null) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/cart.jsp");
			dispatcher.forward(request, response);
			return;
		}
		
		try {
			int id = Integer.parseInt(idParam);
			
			ListLogic logic = new ListLogic();
			Goods goods = logic.get(id);
			
			request.setAttribute("goods", goods);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/cartadd.jsp");
            dispatcher.forward(request, response);
		} catch(NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect("ListServlet");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String idParam = request.getParameter("id");
		String quantity = request.getParameter("num");
		
		try {
			int id = Integer.parseInt(idParam);
			int num = Integer.parseInt(quantity);
			
			ListLogic logic = new ListLogic();
            Goods goods = logic.get(id);
			
			HttpSession session = request.getSession();
			List<Cart> cartList = (List<Cart>) session.getAttribute("cartlist");

			if (cartList == null) {
				cartList = new ArrayList<>();
			}
			
			Cart cart = new Cart(goods, num);
			cartList.add(cart);
			
			session.setAttribute("cartlist", cartList);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/cart.jsp");
			dispatcher.forward(request, response);
		
		} catch(NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect("ListServlet");
		}
	}

}
