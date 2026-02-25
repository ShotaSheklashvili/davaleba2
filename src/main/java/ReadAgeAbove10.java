import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReadAgeAbove10 {

    public static void main(String[] args) {

        try {
            Connection connection = Conect.getConnection();

            String sql = "SELECT * FROM person WHERE age > 10";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("Persons with age > 10:");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("last_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("sqesi")
                );
            }

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}