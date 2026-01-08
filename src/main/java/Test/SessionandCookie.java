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

@WebServlet(name = "SessionandCookie", urlPatterns = {"/SessionandCookie"})
public class SessionandCookie extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        /* -------- CREATE SESSION -------- */
        HttpSession session = req.getSession();
        session.setAttribute("username", "admin");
        session.setAttribute("token", "123wedv");

        /* -------- CREATE COOKIE -------- */
        Cookie cookie = new Cookie("username", "admin");
        cookie.setMaxAge(60 * 60); // 1 hour
        resp.addCookie(cookie);

        /* -------- DISPLAY SESSION -------- */
        out.println("<h2>Session Values:</h2>");
        out.println("Username: " + session.getAttribute("username") + "<br>");
        out.println("Token: " + session.getAttribute("token") + "<br><br>");

        /* -------- DISPLAY COOKIES -------- */
        out.println("<h2>Cookie Values:</h2>");
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                    out.println("Cookie Username: " + c.getValue() + "<br>");
                }
            }
        } else {
            out.println("No cookies found<br>");
        }
    }
}



///*// exam point of view



// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
// */
//package Test;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.Cookie;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
///**
// *
// * @author surajghimire
// */
//@WebServlet(name = "SessionandCookie", urlPatterns = {"/SessionandCookie"})
//public class SessionandCookie extends HttpServlet {
//
//   @Override
//protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//        throws ServletException, IOException {
//
//    Cookie cookie = new Cookie("username", "admin");
//    //to expire cookie
//    cookie.setMaxAge(-1);
//    resp.addCookie(cookie);
//}
//
//   // creation session
//// session expire
////session.invalidate();
////    @Override
////    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
////        HttpSession session=req.getSession();
////        session.setAttribute("username", "admin");
////        session.setAttribute("token", "123wedv");
////    }
//
//      
//
//}