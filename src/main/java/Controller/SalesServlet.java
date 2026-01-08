package Controller;
import Model.DBConnect;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SalesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            Connection con = DBConnect.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM sales ORDER BY sale_date DESC");

            String table = "<table border='1' class='display_table'>";
            table += "<tr><th>Sale ID</th><th>Item Name</th><th>Price</th><th>Quantity</th><th>Total</th><th>Sale Date</th></tr>";

            while (rs.next()) {
                table += "<tr>";
                table += "<td>" + rs.getInt("id") + "</td>";
                table += "<td>" + rs.getString("item_name") + "</td>";
                table += "<td>" + rs.getInt("price") + "</td>";
                table += "<td>" + rs.getInt("quantity") + "</td>";
                table += "<td>" + rs.getInt("total") + "</td>";
                table += "<td>" + rs.getTimestamp("sale_date") + "</td>";
                table += "</tr>";
            }

            table += "</table>";
            out.println(table);

        } catch (Exception ex) {
            out.println("Error: " + ex.getMessage());
        }
    }
}
