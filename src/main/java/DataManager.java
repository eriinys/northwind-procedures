import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Date;
import java.time.LocalDate;
import java.util.*;
import java.sql.*;

public class DataManager{
    private BasicDataSource dataSource;

    public DataManager(String user, String password) {
        this.dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(user);
        dataSource.setPassword(password);
    }

    public void custOrderHistory(String customerId){
        String sql = "{CALL CustOrderHist(?)}";
        try(Connection conn = dataSource.getConnection();
        CallableStatement cs = conn.prepareCall(sql)){

            cs.setString(1, customerId);

            System.out.println("""
                    Product Name                    TOTAL
                    ------------------------------- ------""");

            try(ResultSet rs = cs.executeQuery()){
                while(rs.next()){
                    String pn = rs.getString("ProductName");
                    double total = rs.getDouble("TOTAL");
                    System.out.printf("%-32s %-5.2f%n", pn, total);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void salesByYear(LocalDate startDate, LocalDate endDate){
        String sql = "{CALL `Sales by Year`(?, ?)}";
        try(Connection conn = dataSource.getConnection();
            CallableStatement cs = conn.prepareCall(sql)){

            cs.setDate(1, Date.valueOf(startDate));
            cs.setDate(2, Date.valueOf(endDate));

            System.out.println("""
                    Shipped Date  OrderID Subtotal Year
                    ------------- ------- -------- ----""");

            try(ResultSet rs = cs.executeQuery()){
                while(rs.next()){
                    LocalDate shippedDate = rs.getDate("ShippedDate").toLocalDate();
                    int orderId = rs.getInt("OrderID");
                    double subtotal = rs.getDouble("Subtotal");
                    int year = rs.getInt("Year");
                    System.out.printf("%-13s %-7d %-8.2f %-4d%n", shippedDate, orderId, subtotal, year);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void salesByCategory(String categoryName, int orderYear){
        String sql = "{CALL SalesByCategory(?, ?)";
        try(Connection conn = dataSource.getConnection();
        CallableStatement cs = conn.prepareCall(sql)){

            cs.setString(1, categoryName);
            cs.setInt(2, orderYear);

            System.out.println("""
                    Product Name                    Subtotal
                    ------------------------------- --------""");

            try(ResultSet rs = cs.executeQuery()){
                while(rs.next()){
                    String productName = rs.getString("ProductName");
                    double totalPurchase = rs.getDouble("TotalPurchase");
                    System.out.printf("%-32s %-9.2f", productName, totalPurchase);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}