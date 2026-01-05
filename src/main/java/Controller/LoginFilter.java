package Controller;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//@WebFilter("/*")
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String contextPath = req.getContextPath();
        String uri = req.getRequestURI();

        HttpSession session = req.getSession();

        boolean loggedIn = (session != null && session.getAttribute("username") != null);
        boolean loginRequest =
                uri.equals(contextPath + "/Login") ||
                uri.equals(contextPath + "/View/LoginUser.jsp");

        if (loggedIn || loginRequest) {
            chain.doFilter(request, response);
        } else {
            chain.doFilter(request, response);
//            resp.sendRedirect(contextPath + "/View/LoginUser.jsp");
        }
    }
}
