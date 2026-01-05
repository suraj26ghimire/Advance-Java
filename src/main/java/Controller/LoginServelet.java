
package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.xml.registry.infomodel.User;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Model.user;
import javax.servlet.http.HttpSession;

/**
 *
 * @author surajghimire
 */
@WebServlet(name = "LoginServelet", urlPatterns = {"/Login"})
public class LoginServelet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    try{
       String username= req.getParameter("username");
     String password= req.getParameter("password"); 
       user usr= new user();
        usr.setUsername(username);
         usr.setPassword(password);
         boolean result= usr.loginCheck();
         if(result==true){
             HttpSession s=req.getSession();
             s.setAttribute("username", username);
         }
             resp.getWriter().println(result);
         
         
    }catch(Exception ex){
    resp.getWriter().println(ex.getMessage());
}
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s=req.getSession();
        s.invalidate();
           resp.sendRedirect(req.getContextPath() + "/View/LoginUser.jsp");
        }
    

}
