package PreparedStatement;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class PreparedStatementDML {
    public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入id:");
        String id = scanner.nextLine();
        System.out.println("请输入content:");
        String content = scanner.nextLine();


        Properties properties = new Properties();
        properties.load(new FileInputStream("src\\exercise"));
        //获取相关值
        String driver = properties.getProperty("driver");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");

        //注册驱动
        Class.forName(driver);
        //得到连接
        Connection connection = DriverManager.getConnection(url, user, password);
        //添加记录
        String sql_insert = "insert into news values(?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql_insert);
        //给？赋值
        preparedStatement.setString(1,id);
        preparedStatement.setString(2,content);
        //执行dml语句
        int rows = preparedStatement.executeUpdate();
        System.out.println(rows > 0 ? "成功" : "失败");

        //关闭连接
        preparedStatement.close();
        connection.close();
    }
}
