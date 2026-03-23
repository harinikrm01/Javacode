import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateJava {

    public static void update() throws Exception {

        String url = "jdbc:mysql://127.0.0.1:3306/studentdb";
        String username = "root";
        String password = "0123";

        String query = "update students set marks=? where id=?";

        Connection con = DriverManager.getConnection(url, username, password);

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, 95);
        pst.setInt(2, 1);

        pst.executeUpdate();

        con.close();

        System.out.println("Student Updated");
    }

    public static void main(String[] args) throws Exception {
        update();
    }
}
