package blood1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Invalid Username or Password</h2>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: ");
            out.println("<input type='text' name='username' required><br><br>");

            out.println("Password: ");
            out.println("<input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");

            out.println("</form>");

            out.println("<hr>");
            out.println("Register Number: YOUR_REGISTER_NUMBER");
            out.println("<br>Server Time: " + new Date());

            out.println("</body></html>");
        }
    }
}