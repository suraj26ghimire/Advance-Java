package Test;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import util.DBConnect;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;


public class InsertServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Connection con = DBConnect.getConnection();

            // --------- Using Statement ----------
            Statement st = con.createStatement();
            String sql1 = "INSERT INTO tbl_user(username, password) " +
                          "VALUES ('" + username + "', '" + password + "')";
            st.executeUpdate(sql1);

            // --------- Using PreparedStatement ----------
            String sql2 = "INSERT INTO tbl_user(username, password) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql2);
            ps.setString(1, username + "_ps");  // added suffix to distinguish
            ps.setString(2, password + "_ps");
            ps.executeUpdate();

            con.close();

            out.println("<h3>Data inserted successfully using Statement and PreparedStatement!</h3>");
            out.println("<p>Check your database 'tbl_user' table.</p>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
