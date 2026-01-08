
package Test;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LifeCycleServlet extends HttpServlet {

    // Called only once when servlet is initialized
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("Servlet initialized: init() method called");
    }

    // Called for every client request
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("Request received: doGet() method called");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Servlet Life Cycle Demo</h2>");
        out.println("<p>Check server console for lifecycle messages.</p>");
        out.println("</body></html>");
    }

    // Called only once when servlet is destroyed
    @Override
    public void destroy() {
        System.out.println("Servlet destroyed: destroy() method called");
    }
}

