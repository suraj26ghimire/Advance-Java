package Model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class user {

    private String username, password,status;
    private int id;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    

    public boolean update() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "UPDATE tbl_user SET username=?, password=?, status=? WHERE id=?";
        PreparedStatement st = con.prepareStatement(query);

       st.setString(1, username);
       st.setString(2, password);
       st.setString(3, status);
       st.setInt(4, id);
       int affected_rows=st.executeUpdate();
        if (affected_rows>0) {
            return true;
            
        }else{
        return false;
        }

    }

    public void save() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "INSERT INTO tbl_user(username, password, status) VALUES (?,?,?)";
        PreparedStatement st = con.prepareStatement(query);

        st.setString(1, this.username);
        st.setString(2, this.password);
        st.setString(3, this.status);
        

        st.executeUpdate();
        System.out.println("executed");
    }

    public boolean delete() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "DELETE FROM tbl_user WHERE id = ?";
        PreparedStatement st = con.prepareStatement(query);

        st.setInt(1, this.id);

        return st.executeUpdate() > 0;
    }

    public String[][] getAllData() throws Exception {
        int rows = 0;
        Connection con = DBConnect.getConnection();
        String query = "SELECT * FROM tbl_user";
        PreparedStatement stmt = con.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) rows++;

        int cols = rs.getMetaData().getColumnCount();
        String[][] data = new String[rows][3];

        rs = stmt.executeQuery();
        int r = 0;

        while (rs.next()) {
            data[r][0] = rs.getString("id");
            data[r][1] = rs.getString("username");
            data[r][2] = rs.getString("status");
            
            r++;
        }

        return data;
    }

    public String[] getOne() throws Exception {
        Connection con = DBConnect.getConnection();
        String query = "SELECT * FROM tbl_user WHERE id=?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, this.id);

        ResultSet rs = stmt.executeQuery();
        rs.next();

        String[] data = new String[5];
        data[0] = rs.getString("id");
        data[1] = rs.getString("username");
        data[2] = rs.getString("status");
        
        return data;
    }
    
   public boolean activateuser() throws Exception {

    Connection con = DBConnect.getConnection();
    String query = "UPDATE tbl_user SET status = ? WHERE id = ?";
    PreparedStatement st = con.prepareStatement(query);

    st.setString(1, "active");
    st.setInt(2, this.id);

    int affectedRows = st.executeUpdate();

    return affectedRows > 0;
}

public boolean suspenduser() throws Exception {

    Connection con = DBConnect.getConnection();
    String query = "UPDATE tbl_user SET status = ? WHERE id = ?";
    PreparedStatement st = con.prepareStatement(query);

    st.setString(1, "suspend");
    st.setInt(2, this.id);

    int affectedRows = st.executeUpdate();

    return affectedRows > 0;
}

public boolean loginCheck() throws Exception {
    boolean status = false;

    Connection con = DBConnect.getConnection();
    String query = "SELECT * FROM tbl_user WHERE username=? AND password=? AND status='Active'";
    PreparedStatement stmt = con.prepareStatement(query);

    stmt.setString(1, this.username);
    stmt.setString(2, this.password);

    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {
        status = true;
    }

    rs.close();
    stmt.close();
    con.close();

    return status;
}
public static void main(String[] args) throws Exception {
    user usr = new user();
    usr.setUsername("admin");
    usr.setPassword("admin");

    System.out.println(usr.loginCheck());
}

    
}
