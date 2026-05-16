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
 * Servlet implementation class Serv02
 */
@WebServlet("/Serv02")
public class Serv02 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Serv02() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String userName = "";
    	String gameName = "";
    	
    	HttpSession session = request.getSession();
    	userName = (String)session.getAttribute("UserName");
    	gameName = (String)session.getAttribute("GameName");
    	
    	PrintWriter out = response.getWriter();
    	out.println("<html>");
    	out.println("<head>");
    	out.println("<title>セッションオブジェクトの取得</title>");
    	out.println("</head>");
    	out.println("<body>");
    	out.println("<h1>セッションオブジェクトの取得（ページ2）</h1>");
    	out.println("<p>あなたの名前："+ userName +"</p>");
    	out.println("<p>好きなゲーム："+ gameName +"</p>");
    	out.println("<p>セッションID："+ session.getId() +"</p>");
    	out.println("<a href=\"Serv01\">前のサーブレットに戻る</a>");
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
