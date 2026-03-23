import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertJava {

    public static void insert() throws Exception {

        String url = "jdbc:mysql://127.0.0.1:3306/studentdb";
        String username = "root";
        String password = "0123";

        String query = "insert into students(id,name,course,mark) values(?,?,?,?)";

        Connection con = DriverManager.getConnection(url, username, password);

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, 1);
        pst.setString(2, "Harini");
        pst.setString(3, "Java");
        pst.setInt(4, 85);

        pst.executeUpdate();

        con.close();

        System.out.println("Student Inserted");
    }

    public static void main(String[] args) throws Exception {
        insert();
    }
}