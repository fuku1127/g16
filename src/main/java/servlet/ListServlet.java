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
import model.AuthLogic;
import model.Goods;
import model.ListLogic;

/**
 * Servlet implementation class ListServlet
 */
@WebServlet("/ListServlet")
public class ListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private AuthLogic authLogic = new AuthLogic();
	private ListLogic listLogic = new ListLogic();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		HttpSession session = request.getSession();
		
		if (authLogic.isLoggedIn(session)) {
//			List<Goods> goodsList = listLogic.get(getServletContext());
			ListLogic logic = new ListLogic();
			List<Goods> list = logic.get();
			
			request.setAttribute("goodsList", list);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/list.jsp");
			dispatcher.forward(request, response);
		} else {
			 RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/login.jsp");
	         dispatcher.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String keyword = request.getParameter("keyword");
		if (keyword == null) {
			keyword = "";
		}
		
//		List<Goods> goodsList = listLogic.search(getServletContext(), keyword);
		
//		request.setAttribute("goodsList", goodsList);
		
		ListLogic logic = new ListLogic();
		List<Goods> list = logic.search(keyword);
		
		request.setAttribute("goodsList", list);
		
		if (list.isEmpty()) {
			request.setAttribute("msg", "商品がありません");
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/list.jsp");
		dispatcher.forward(request, response);
	}
}
