package SampleSessionCtrl2_Serv;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class Serv01
 */
@WebServlet("/Serv01")
public class Serv01 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Serv01() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	//TODO ページ２→１の遷移時、セッションが保持できない原因を解決する（使用ブラウザ：Floorp）
    	String userName = request.getParameter("UserName");
    	String gameName = request.getParameter("GameName");
    	
    	HttpSession session = request.getSession();
    	session.setAttribute("UserName", userName);
    	session.setAttribute("GameName", gameName);
    	session.setMaxInactiveInterval(60);
    	
    	PrintWriter out = response.getWriter();
    	out.println("<html>");
    	out.println("<head>");
    	out.println("<title>セッションの生成</title>");
    	out.println("</head>");
    	out.println("<body>");
    	out.println("<h1>セッションの生成（ページ1）</h1>");
    	out.println("<p>あなたの名前："+ userName +"</p>");
    	out.println("<p>好きなゲーム："+ gameName +"</p>");
    	out.println("<p>セッションID："+ session.getId() +"</p>");
    	out.println("<a href=\"Serv02\">次のサーブレット呼び出し</a>");
    	out.println("</body>");
    	out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
