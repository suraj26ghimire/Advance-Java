package Controller;

import Model.CartRequest;
import com.sun.org.apache.bcel.internal.generic.BALOAD;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.Buffer;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.annotation.WebServlet;
import java.util.Arrays;

@WebServlet(name = "cartrequestservlet", urlPatterns = {"/savePurchase"})
public class CartRequestHandler extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Gson gson = new Gson();
            BufferedReader reader = req.getReader();
//        resp.getWriter().println(reader.readLine());
            CartRequest cart = gson.fromJson(reader, CartRequest.class);
//            System.out.println(cart.getItemDetails().getFirst().getItemname());
            cart.saveCart();
            resp.getWriter().println("https://test-pay.khalti.com/wallet?pidx=kUApqWXnaBvpFKp56pR6DL");
        } catch (Exception ex) {
            resp.getWriter().println(ex.getMessage());
            System.out.println(ex.getMessage());
            Logger.getLogger(CartRequestHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            CartRequest cart = new CartRequest();
            String[][] data=cart.getPurchaseData();

            String table = "<table border='1' class='display_table'>";
            table += "<tr><th>ID</th><th>Date</th><th>Vendor</th><th>Action</tr>";

            for (int i = 0; i < data.length; i++) {
                table += "<tr>";
                String id = data[i][0];

                for (int j = 0; j < data[i].length; j++) {
                    table += "<td>" + data[i][j] + "</td>";
                }
                table += "<td><a href='viewBill.jsp?purchase_id=" + id + "' class='btn success'>View Bill</a></td>";
                table += "</tr>";
            }

            table += "</table>";
            resp.getWriter().println(table);
        } catch (Exception ex) {
            Logger.getLogger(CartRequestHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
