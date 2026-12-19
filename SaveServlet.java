package blood1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        Cookie userCookie = new Cookie("username", username);
        userCookie.setMaxAge(7 * 24 * 60 * 60);
        userCookie.setPath(request.getContextPath().isEmpty()
                ? "/" : request.getContextPath());

        response.addCookie(userCookie);

        out.println("<html><body>");
        out.println("<h2>Username Saved Successfully</h2>");
        out.println("<a href='WelcomeServlet'>Go to Welcome Page</a>");

        out.println("<hr>");
        out.println("Register Number: 721225ADDA08");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}