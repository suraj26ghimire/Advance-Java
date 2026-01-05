
package Controller;
import Model.Item;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Level;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.registry.infomodel.User;
import Model.user;
import com.google.gson.Gson;
import java.util.logging.Logger;

/**
 * @author surajghimire
 */
@WebServlet(name = "UserServlet", urlPatterns = {"/user"})
public class userServlet extends HttpServlet {
 @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String status= "pending";
         
            user usr= new user();
            usr.setUsername(username);
            usr.setPassword(password);
            usr.setStatus(status);
            
            if(req.getParameter("id")!=null){
                
            int id = Integer.parseInt(req.getParameter("id"));
            usr.setId(id);
            usr.update();
            out.println(".....Data Inserted Scussfully.....");

            }

            usr.save();

            out.println("Data inserted successfully!");
        } catch (Exception ex) {
            resp.getWriter().println("Error inserting data: " + ex.getMessage());
           
        }
    }
  @Override
  
protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    resp.setContentType("text/html;charset=UTF-8");

    try (PrintWriter out = resp.getWriter()) {

        user usr= new user();

       
        if (req.getParameter("id") != null) {

            int id = Integer.parseInt(req.getParameter("id"));
            usr.setId(id);

            String[] data = usr.getOne(); // assuming this returns single item data

            Gson gson = new Gson();
            String json = gson.toJson(data);

            resp.setContentType("application/json;charset=UTF-8");
            out.print(json);
            return;
        }

        /* ===== Otherwise → return HTML table ===== */
        String[][] data = usr.getAllData();

        StringBuilder table = new StringBuilder();
        table.append("<table border='1' class='display_table'>");
        table.append("<tr>")
             .append("<th>ID</th>")
             .append("<th>Username</th>")
             .append("<th>Status</th>")
             .append("<th colspan='2'>Action</th>")
             .append("</tr>");

        for (int i = 0; i < data.length; i++) {
            table.append("<tr>");

            String id = data[i][0];
            for (int j = 0; j < data[i].length; j++) {
                
                table.append("<td>").append(data[i][j]).append("</td>");
            }

           table.append("<td>")
            .append("<button onclick='suspendUser(" + id + ")' class='btn delete'>Suspend</button>")
            .append("</td>");


            table.append("<td>")
          .append("<button onclick='activateUser(\"" + id + "\")' class='btn successes'>Activate</button>")
          .append("</td>");


            table.append("</tr>");
        }

        table.append("</table>");
        out.print(table.toString());

    } catch (Exception ex) {
        resp.getWriter().println("Error: " + ex.getMessage());
        Logger.getLogger(itemServlet.class.getName())
              .log(Level.SEVERE, null, ex);
    }
}

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            user usr = new user();
            int id = Integer.parseInt(req.getParameter("id"));
            usr.setId(id);
            if (req.getParameter("action").equals("activate")) {
                usr.activateuser();
                resp.getWriter().println("User Activated Successfully");
            } else if (req.getParameter("action").equals("suspend")) //                user.suspendUser();
            {
                usr.suspenduser();
                resp.getWriter().println("User Suspended Successfully");
            }
        } catch (Exception ex) {
            resp.getWriter().println(ex.getMessage());
            Logger.getLogger(userServlet.class.getName()).log(Level.SEVERE, null, ex);
        }

    }



}
