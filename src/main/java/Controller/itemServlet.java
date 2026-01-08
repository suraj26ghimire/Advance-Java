
package Controller;

import Model.DBConnect;
import Model.Item;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class itemServlet extends HttpServlet {

//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        System.out.println(req.getParameter("itemname"));
//        PrintWriter out = resp.getWriter();
//
//        try {
//            String itemname = req.getParameter("itemname");
//            String remarks = req.getParameter("remarks");
//            int price = Integer.valueOf(req.getParameter("price"));
//            int quantity = Integer.valueOf(req.getParameter("quantity"));
//            
//
//            Connection con = DBConnect.getConnection();
//
//            Item item = new Item();
//            item.setItemname(itemname);
//            item.setPrice(price);
//            item.setQuantity(quantity);
//            item.setRemarks(remarks);
//            
//            if(req.getParameter("id")!=null){
//                int id=Integer.valueOf(req.getParameter("id"));
//                item.setId(id);
//                item.update();
//                out.println("Data Updated successfully...............");
//            }else{
//                 item.save();
//                 out.println("Data Inserted successfully..");
//            }
//           
//
//            
//
//        } catch (Exception ex) {
//            out.println("error " + ex.getMessage());
//        }
//    }
    
    @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    PrintWriter out = resp.getWriter();

    try {
if ("purchase".equals(req.getParameter("action"))) {

    int itemId = Integer.parseInt(req.getParameter("itemId"));
    int buyQty = Integer.parseInt(req.getParameter("buyQty"));

    Item item = new Item();
    item.setId(itemId);

    // Fetch item details first
    item.loadFromDB(); // <-- you need a method to load item_name, price, quantity

    boolean success = item.decreaseStock(buyQty);

    if (success) {
        // Record sale
        Connection con = DBConnect.getConnection();
        String sql = "INSERT INTO sales(item_id, item_name, price, quantity, total) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, itemId);
        ps.setString(2, item.getItemname()); // make sure getItemname() returns correct value
        ps.setInt(3, item.getPrice());
        ps.setInt(4, buyQty);
        ps.setInt(5, item.getPrice() * buyQty);
        ps.executeUpdate();

        resp.getWriter().println("Purchase successful. Stock updated and sale recorded.");
    } else {
        resp.getWriter().println("Not enough stock available.");
    }
    return;
}



        /* =======================
           PURCHASE / STOCK UPDATE
           ======================= */
        if ("purchase".equals(req.getParameter("action"))) {

            int itemId = Integer.parseInt(req.getParameter("itemId"));
            int buyQty = Integer.parseInt(req.getParameter("buyQty"));

            Item item = new Item();
            item.setId(itemId);

            boolean success = item.decreaseStock(buyQty);

            if (success) {
                out.println("Purchase successful. Stock updated.");
            } else {
                out.println("Not enough stock available.");
            }
            return;
        }

        /* =======================
           INSERT / UPDATE ITEM
           ======================= */
        String itemname = req.getParameter("itemname");
        String remarks = req.getParameter("remarks");
        int price = Integer.parseInt(req.getParameter("price"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        Item item = new Item();
        item.setItemname(itemname);
        item.setPrice(price);
        item.setQuantity(quantity);
        item.setRemarks(remarks);

        if (req.getParameter("id") != null) {
            int id = Integer.parseInt(req.getParameter("id"));
            item.setId(id);
            item.update();
            out.println("Data Updated successfully.");
        } else {
            item.save();
            out.println("Data Inserted successfully.");
        }

    } catch (Exception ex) {
        out.println("Error: " + ex.getMessage());
    }
}


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Item item = new Item();

            if (req.getParameter("id") != null) {
                item.setId(Integer.valueOf(req.getParameter("id")));
                String data[] = item.getOne();

                Gson gson = new Gson();
                String json = gson.toJson(data);
                resp.getWriter().println(json);
                return;
            }
            if(req.getParameter("method")!=null && req.getParameter("method").equals("dropdown")){
//                resp.getWriter().println("dfjkl");
              
                 String data[][] = item.getAllData();
                 Gson gson = new Gson();
                String json = gson.toJson(data);
                resp.getWriter().println(json);
                return;
            }

            String data[][] = item.getAllData();
            String table = "<table border='1' class='display_table'>";
            table += "<tr><th>ID</th><th>ItemName</th><th>Price</th><th>Quantity</th><th>Remarks</th></tr>";

            for (int i = 0; i < data.length; i++) {
                table += "<tr>";
                String id = data[i][0];

                for (int j = 0; j < data[i].length; j++) {
                    table += "<td>" + data[i][j] + "</td>";
                }

                table += "<td><button onclick='DeleteItem(" + id + ");' class='btn delete'>Delete</button></td>";
                table += "<td><a href='updateItem.jsp?id=" + id + "' class='btn success'>Edit</a></td>";
                table += "</tr>";
            }

            table += "</table>";
            resp.getWriter().println(table);

        } catch (Exception ex) {
            resp.getWriter().println(ex.getMessage());
            
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Item item = new Item();
            int id = Integer.valueOf(req.getParameter("id"));
            item.setId(id);
            item.delete();
            resp.getWriter().println("data Deleted Successfully");

        } catch (Exception ex) {
            resp.getWriter().println("can not delete Data \n" + ex.getMessage());
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
       
        PrintWriter out = resp.getWriter();
        out.println(req.getParameter("itemname"));

        try {
            String itemname = req.getParameter("itemname");
            String remarks = req.getParameter("remarks");
            int price = Integer.valueOf(req.getParameter("price"));
//            int quantity = Integer.valueOf(req.getParameter("quantity"));
//            int id = 19;

            Connection con = DBConnect.getConnection();

//            Item item = new Item();
//            item.setItemname(itemname);
//            item.setPrice(price);
//            item.setQuantity(quantity);
//            item.setRemarks(remarks);
//            item.setId(id);
//            item.update();

            out.println("Data Updated successfully..");

        } catch (Exception ex) {
            out.println("error " + ex.getMessage());
        }
    }
}
