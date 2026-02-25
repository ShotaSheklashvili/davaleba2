import java.sql.*;

public class Conect {
    private static final String URL = "jdbc:postgresql://localhost:5432/Test_JDBC";
    private static final String USER = "postgres";
    private static final String PASSWORD = "5999814559";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);

    }
}
