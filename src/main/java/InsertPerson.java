import java.sql.*;
import java.util.Scanner;

public class InsertPerson {

    public static void main(String[] args) {
       Scanner scanner=new Scanner(System.in);

       try {
           Connection connection = Conect.getConnection();

           String sql="INSERT INTO person(id, name, last_name, age, sqesi) VALUES(?,?,?,?,?)";
           PreparedStatement ps = connection.prepareStatement(sql);

           for(int i=0; i<3; i++){
               int id = Integer.parseInt(scanner.nextLine());

               String name=scanner.nextLine();

               String lastName= scanner.nextLine();

               int age = Integer.parseInt(scanner.nextLine());

               String sqesi =scanner.nextLine();

               ps.setInt(1,id);
               ps.setString(2,name);
               ps.setString(3,lastName);
               ps.setInt(4,age);
               ps.setString(5,sqesi);

               ps.executeUpdate();
           }
           connection.close();
       }
       catch (Exception e){
           e.printStackTrace();
       }
    }
}
