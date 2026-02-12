import java.sql.*;

//import static java.lang.Class.forName;

public class student {
    public static void main(String[] args) throws SQLException {
        //1.import package
        //2.load and register the drive
        //class.forName("com.mysql.ci.jdbc.Drive");
        //3.establish connection
        String url="jdbc:mysql://localhost:3306/project";
        String user_name="root";
        String password="kuttydhanush@434";
        Connection con=DriverManager.getConnection(url,user_name,password);
      //4.statement
      //  Statement st=con.createStatement();
        int rool_no=2;
        String Tname="Team-2";
        String sql="insert into Seminor values"+"("+rool_no+",'"+Tname+"')";
        PreparedStatement st=con.prepareStatement(sql);
        int ans=st.executeUpdate(sql);
        System.out.println(ans+"row's Affected");
       //rs.next();
     //  System.out.println(rs.getInt(1)+" "+
         //      rs.getString(2)+" "+
           //    rs.getInt(3));
      // while(rs.next()){
        //   System.out.println(rs.getInt(1)+" "+
          //         rs.getString(2)+" "+
            //       rs.getInt(3));
       //}
       con.close();
    }
}
