package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CartRequest {

    private List<Item> itemDetails;
    private String vendor;
    private String transaction_date;
    private int purchase_id;

    public int getPurchase_id() {
        return purchase_id;
    }

    public void setPurchase_id(int purchase_id) {
        this.purchase_id = purchase_id;
    }

    public List<Item> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<Item> itemDetails) {
        this.itemDetails = itemDetails;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getTransaction_date() {
        return transaction_date;
    }

    public void setTransaction_date(String transaction_date) {
        this.transaction_date = transaction_date;
    }

    public void saveCart() throws Exception {

        String purchaseSQL
                = "INSERT INTO tbl_purchase (date, vendor) VALUES (?, ?)";

        String purchaseDetailSQL
                = "INSERT INTO tbl_purchase_detail "
                + "(item_name, price, quantity, purchase_id) VALUES (?, ?, ?, ?)";

        String updateItemSQL
                = "UPDATE tbl_item SET quantity = quantity + ? WHERE id = ?";

        Connection con = null;

        try {
            con = DBConnect.getConnection();
            con.setAutoCommit(false); // BEGIN TRANSACTION

            int purchaseId;

            // Insert into tbl_purchase
            try (PreparedStatement ps
                    = con.prepareStatement(purchaseSQL, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, this.transaction_date);
                ps.setString(2, this.vendor);
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new Exception("Failed to generate purchase ID");
                    }
                    purchaseId = rs.getInt(1);

                }
                System.out.println(purchaseId);
            }

//             Insert purchase details & update item stock
            try (PreparedStatement psDetails = con.prepareStatement(purchaseDetailSQL); PreparedStatement psUpdateItem = con.prepareStatement(updateItemSQL)) {

                for (Item item : itemDetails) {

                    psDetails.setString(1, item.getItemname());
                    psDetails.setInt(2, item.getPrice());
                    psDetails.setInt(3, item.getQuantity());
                    psDetails.setInt(4, purchaseId);
                    psDetails.executeUpdate();

                    psUpdateItem.setInt(1, item.getQuantity());
                    psUpdateItem.setInt(2, item.getId());
                    psUpdateItem.executeUpdate();
                }
            }

            con.commit(); // COMMIT
            System.out.println("Cart saved successfully. Purchase ID = " + purchaseId);

        } catch (Exception ex) {
            if (con != null) {
                con.rollback(); // ROLLBACK
            }
            System.out.println(ex.getMessage());
//            throw new Exception("Transaction failed. Rolled back.", ex);

        } finally {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }

    public String[][] getPurchaseData() throws Exception {

        int rows = 0;
        Connection con = DBConnect.getConnection();
        String query = "select * from tbl_purchase";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            rows++;
        }
//        rs.first();
        String[][] data = new String[rows][3];
        rs = stmt.executeQuery();
        int r = 0;
        while (rs.next()) {
            data[r][0] = rs.getString("id");
            data[r][1] = rs.getString("date");
            data[r][2] = rs.getString("vendor");
            r++;
        }
        return data;
    }

    public void setCartFromDb() throws Exception {

        Connection con = DBConnect.getConnection();
        String query1 = "select * from tbl_purchase where id=?";
        String query2 = "select * from tbl_purchase_detail where purchase_id=?";
        PreparedStatement stmt = con.prepareStatement(query1);
        stmt.setInt(1, this.purchase_id);
        ResultSet rs = stmt.executeQuery();
        if (!rs.next()) {
            throw new Exception("Data not found");
        }
        this.setTransaction_date(rs.getString("date"));
        this.setVendor(rs.getString("vendor"));

//        getting data from purchase`-item-details
        stmt = con.prepareStatement(query2);
        stmt.setInt(1, this.purchase_id);
        rs = stmt.executeQuery();
        if (!rs.next()) {
            throw new Exception("Data detils not found");
        }
        List<Item> itemlist=new ArrayList<Item>();
        do{
            Item item=new Item();
            item.setId(rs.getInt("id"));
            item.setPrice(rs.getInt("price"));
            item.setQuantity(rs.getInt("quantity"));
            item.setItemname(rs.getString("item_name"));
            itemlist.add(item);
        }while(rs.next());
        this.setItemDetails(itemlist);

    }

    public static void main(String[] args) {
        try {
            CartRequest cart = new CartRequest();
            cart.setPurchase_id(10);
            cart.setCartFromDb();
            System.out.println(cart.getItemDetails().size());
        } catch (Exception ex) {
            Logger.getLogger(CartRequest.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
