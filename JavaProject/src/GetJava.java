import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GetJava {

    public static void get() throws Exception {

        String url = "jdbc:mysql://127.0.0.1:3306/studentdb";
        String username = "root";
        String password = "0123";

        String query = "select * from students";

        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement pst = con.prepareStatement(query);

        ResultSet rs = pst.executeQuery();

        while(rs.next())
        {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            String subject = rs.getString(3);
            int mark = rs.getInt(4);

            System.out.println(id + " " + name + " " + subject + " " + mark);
        }

        con.close();
    }

    public static void main(String[] args) throws Exception {
        get();
    }
}