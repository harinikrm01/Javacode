import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteJava {

    public static void delete() throws Exception {

        String url = "jdbc:mysql://127.0.0.1:3306/studentdb";
        String username = "root";
        String password = "0123";

        String query = "delete from students where id=?";

        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, 1);   

        pst.executeUpdate();

        con.close();

        System.out.println("Student Deleted");
    }

    public static void main(String[] args) throws Exception {
        delete();
    }
}