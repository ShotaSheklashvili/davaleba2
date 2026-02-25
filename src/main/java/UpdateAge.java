import java.sql.Connection;
import java.sql.Statement;

public class UpdateAge {

    public static void main(String[] args) {

        try {
            Connection connection = Conect.getConnection();

            String sql = "UPDATE person SET age = age + 1";
            Statement stmt = connection.createStatement();

            int rowsAffected = stmt.executeUpdate(sql);

            System.out.println("Ages updated successfully!");
            System.out.println("Rows affected: " + rowsAffected);

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}