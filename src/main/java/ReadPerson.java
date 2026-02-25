import java.sql.*;
public class ReadPerson {
    public static void main(String[] args) {
        try {
            Connection connection=Conect.getConnection();

            String sql ="SELECT * FROM person";
            Statement s= connection.createStatement();
            ResultSet rs=s.executeQuery(sql);

            while (rs.next()){
                System.out.println(rs.getInt("id")+"="+
                                    rs.getString("name")+"="+
                                    rs.getString("last_name")+"="+
                                    rs.getInt("age")+"="+
                                    rs.getString("sqesi"));

            }
            connection.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
