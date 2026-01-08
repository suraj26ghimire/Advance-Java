/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.RowSet;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

/**
 *
 * @author 97798
 */
public class Item {

    private String itemname, remarks;
    private int quantity, price, id;

    // Pagination members
    private CachedRowSet crs;
    private int pageSize = 5;

    public String getItemname() {
        return itemname;
    }

    public void setItemname(String itemname) {
        this.itemname = itemname;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean update() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "UPDATE `tbl_item` SET `itemname`=?,`price`=?,`quantity`=?,`remarks`=? WHERE id=?";
        PreparedStatement st = con.prepareStatement(query);
        //binding parameters
        st.setString(1, this.itemname);
        st.setInt(2, this.price);
        st.setInt(3, this.quantity);
        st.setString(4, this.remarks);
        st.setInt(5, this.id);
        int affected_rows = st.executeUpdate();
        if (affected_rows > 0) {
            return true;
        } else {
            return false;
        }
//        System.out.println("executed");
    }

    public void save() throws Exception {
        Connection con = DBConnect.getConnection();
//            Statement st=con.createStatement();
        String query = "INSERT INTO `tbl_item`( `itemname`, `price`, `quantity`, `remarks`) VALUES (?,?,?,?)";
        PreparedStatement st = con.prepareStatement(query);
        //binding parameters
        st.setString(1, this.itemname);
        st.setInt(2, this.price);
        st.setInt(3, this.quantity);
        st.setString(4, this.remarks);
        st.executeUpdate();
        System.out.println("executed");
    }

//    public void update() throws Exception {
//    Connection con = DBConnect.getConnection();
//    String query = "UPDATE `tbl_item` SET `itemname` = ?, `price` = ?, `quantity` = ?, `remarks` = ? WHERE `id` = ?";
//    PreparedStatement st = con.prepareStatement(query);
//    // binding parameters
//    st.setString(1, this.itemname);
//    st.setInt(2, this.price);
//    st.setInt(3, this.quantity);
//    st.setString(4, this.remarks);
//    st.setInt(5, this.id); 
//    st.executeUpdate();
//    System.out.println("updated");
//}
    public boolean delete() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "DELETE FROM `tbl_item` WHERE `id` = ?";
        PreparedStatement st = con.prepareStatement(query);
        st.setInt(1, this.id);
        int affected_row = st.executeUpdate();
        if (affected_row > 0) {
            return true;
        } else {
            return false;
        }
    }
//    public String[][] getAllData(){}

    public String[][] getAllData() throws Exception {
        int rows = 0;
        Connection con = DBConnect.getConnection();
        String query = "select * from tbl_item";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            rows++;
        }
//        rs.first();
        int cols = rs.getMetaData().getColumnCount();
        String[][] data = new String[rows][cols];
        rs = stmt.executeQuery();
        int r = 0;
        while (rs.next()) {
            data[r][0] = rs.getString("id");
            data[r][1] = rs.getString("productname");
            data[r][2] = rs.getString("price");
            data[r][3] = rs.getString("quantity");
            data[r][4] = rs.getString("remarks");
            r++;
        }
        return data;
    }

    public String[] getOne() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "select * from tbl_item where id=?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, this.id);
        ResultSet rs = stmt.executeQuery();
        int cols = rs.getMetaData().getColumnCount();
        rs.next();
        String[] data = new String[cols];
        data[0] = rs.getString("id");
        data[1] = rs.getString("itemname");
        data[2] = rs.getString("price");
        data[3] = rs.getString("quantity");
        data[4] = rs.getString("remarks");
        return data;
    }

    public void initPagination() throws SQLException {
        crs = RowSetProvider.newFactory().createCachedRowSet();
        crs.setUrl("jdbc:mysql://localhost/grocery");
        crs.setUsername("root");
        crs.setPassword("");
        crs.setCommand("SELECT * FROM tbl_item");
        crs.setPageSize(pageSize);
        crs.execute();
    }

    public void showCurrentPage() throws SQLException {
        crs.beforeFirst();
        int rows = 0;
        while (crs.next()) {
            System.out.println(
                    crs.getInt("id") + " | "
                    + crs.getString("itemname") + " | "
                    + crs.getInt("price") + " | "
                    + crs.getInt("quantity") + " | "
                    + crs.getString("remarks")
            );
            rows++;
            if (rows >= pageSize) {
                break;
            }
        }
    }

    public boolean nextPage() throws SQLException {
        if (!crs.isAfterLast()) {
            crs.nextPage();
            return true;
        }
        return false;
    }

    public boolean previousPage() throws SQLException {
        if (!crs.isBeforeFirst()) {
            crs.previousPage();
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        try {
            Item i = new Item();
            i.test();
        } catch (Exception ex) {
            Logger.getLogger(Item.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public boolean decreaseStock(int buyQty) throws Exception {

        // First load full item details
        if (!loadFromDB()) {
            return false; // item not found
        }

        if (this.quantity < buyQty) {
            return false; // not enough stock
        }

        Connection con = DBConnect.getConnection();
        String updateSql = "UPDATE tbl_item SET quantity = quantity - ? WHERE id = ?";
        PreparedStatement psUpdate = con.prepareStatement(updateSql);
        psUpdate.setInt(1, buyQty);
        psUpdate.setInt(2, this.id);
        psUpdate.executeUpdate();

        // Update local object quantity too
        this.quantity -= buyQty;

        return true;
    }
// Load item details from DB by id
public boolean loadFromDB() throws Exception {
    if (this.id == 0) {
        return false; // no id set
    }

    Connection con = DBConnect.getConnection();
    String query = "SELECT * FROM tbl_item WHERE id = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, this.id);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        this.itemname = rs.getString("itemname");
        this.price = rs.getInt("price");
        this.quantity = rs.getInt("quantity");
        this.remarks = rs.getString("remarks");
        return true; // loaded successfully
    } else {
        return false; // item not found
    }
}



    public void test() throws SQLException {
//        RowSet is disconnected 
//you can update data in db from rowset by default
//types - jdbc rowset, cached rowset, xmlrowset/web rowset

        Item item = new Item();
        item.initPagination();
        System.out.println("Page 1:");
        item.showCurrentPage();

        System.out.println("\nNext Page:");
        item.nextPage();
        item.showCurrentPage();

        System.out.println("\nPrevious Page:");
        item.previousPage();
        item.showCurrentPage();

        CachedRowSet rs = RowSetProvider.newFactory().createCachedRowSet();
        rs.setPageSize(5);
        String user = "root";
        String password = "";
        String url = "jdbc:mysql://localhost/grocery";
        rs.setUrl(url);
        rs.setUsername(user);
        rs.setPassword(password);
        rs.setCommand("select * from tbl_item");
        rs.execute();
        rs.nextPage();

        rs.last();
        rs.updateString("itemname", "new itemname fromrowset");
        System.out.println(rs.getRow());

    }
}
