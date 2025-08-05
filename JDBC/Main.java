import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
 public class Main {
    public static void main(String[] args) throws Exception {
  Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/samp", "root", "root");
if (conn!=null) {
            System.out.println("Connection Successful");
        } else {
            System.out.println("Connection Failed");
        }


       String create="create table if not exists info("+" regno int primary key,"+"name varchar(20))";
       Statement ct=conn.createStatement();
        ct.executeUpdate(create);
        System.out.println("Table created Successfully");


        String r1="insert into info values(1,'Kavya')";
        String r2="insert into info values(2,'NEthu')";
        ct.executeUpdate(r1);
        ct.executeUpdate(r2);
         System.out.println("Two rows inserted Successfully");


        String up="update info set name='mounika' where regno=2";
        ct.executeUpdate(up);
        System.out.println("Name updated Successfully");

        String dl="delete from info where regno=2";
        ct.executeUpdate(dl);
        System.out.println("Name Deleted Successfully");
       
    }
}
       