/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Test;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author surajghimire
 */
@WebServlet(name = "SessionandCookie", urlPatterns = {"/SessionandCookie"})
public class SessionandCookie extends HttpServlet {

   @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    Cookie cookie = new Cookie("username", "admin");
    //to expire cookie
    cookie.setMaxAge(-1);
    resp.addCookie(cookie);
}

   // creation session
// session expire
//session.invalidate();
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session=req.getSession();
//        session.setAttribute("username", "admin");
//        session.setAttribute("token", "123wedv");
//    }

      

}
