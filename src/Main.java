import java.sql.*;
import java.util.Scanner;

public class Main{
        private static final String url = "jdbc:mysql://localhost:3306/TechFira_internship";

        private static final String user = "root";

        private static final String password = "03322067460";

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter 1 for READ DATA, Enter 2 for ADD DATA, Enter 3 for UPDATE DATA, Enter 4 for DELETE DATA");
            int option = sc.nextInt();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }

        switch (option){
            case 1 -> {
                try{
                    Connection conn = DriverManager.getConnection(url, user, password);
                    Statement st = conn.createStatement();
                    String query = "SELECT * FROM students";
                    ResultSet re = st.executeQuery(query);

                    while(re.next()){
                        int id = re.getInt("id");
                        String name = re.getString("name");
                        int age = re.getInt("age");
                        System.out.println("ID "+ id);
                        System.out.println("Name "+ name);
                        System.out.println("AGE "+ age);
                        System.out.println("================ JDBC DATABASE CONNECTIVITY ==============");
                    }
                }catch (SQLException e){
                    e.getMessage();
                }
            }
            case 2 -> {
                try{
                    Connection conn = DriverManager.getConnection(url, user, password);
                    Statement st = conn.createStatement();
                    String query = String.format("INSERT INTO students(name, age) VALUES('%s', %d)", "Alina", 22);
                    int rowAffected = st.executeUpdate(query);
                    if(rowAffected>0){
                        System.out.println("Data added successfully: ");
                    }else{
                        System.out.println("Something went wrong:");
                    }
                }catch (SQLException e){
                    e.getMessage();
                }
            }
            case 3 -> {
                try{
                    Connection conn = DriverManager.getConnection(url, user, password);
                    Statement st = conn.createStatement();
                    String query = String.format("UPDATE students SET name = %s WHERE id = %o", "Vishal", 1);
                    int rowAffected = st.executeUpdate(query);
                    if (rowAffected>0){
                        System.out.println("Data Updated Successfully: ");
                    }else {
                        System.out.println("Something went wrong: ");
                    }
                }catch (SQLException e){
                    e.getMessage();
                }
            }
            case 4 -> {
                try{
                    Connection conn = DriverManager.getConnection(url, user, password);
                    Statement st = conn.createStatement();
                    String query = String.format("DELETE FROM students WHERE id = %o",6);
                    int rowAffected = st.executeUpdate(query);
                    if(rowAffected>0){
                        System.out.println("Data Deleted Successfully");
                    }else {
                        System.out.println("Something went wrong");
                    }
                }catch (SQLException e){
                    e.getMessage();
                }
            }
            default -> System.out.println("Something went wrong");
          }
        }
}