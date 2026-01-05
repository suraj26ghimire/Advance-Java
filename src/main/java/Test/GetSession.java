/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Test;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author surajghimire
 */
@WebServlet(name = "GetSession", urlPatterns = {"/GetSession"})
public class GetSession extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      Cookie[] cookie = req.getCookies();

        for (Cookie c : cookie)
            if (c.getName().equals("username")) {
                resp.getWriter().println("Your username is " + c.getValue());
            }
    
    
// accessing session
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session= req.getSession();
//        String username= (String)session.getAttribute("username");
//        resp.getWriter().println("Your username is  "+username);
//    }

  

}
}
