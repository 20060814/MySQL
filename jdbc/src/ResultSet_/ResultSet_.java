package ResultSet_;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class ResultSet_ {
    public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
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
        //得到Statement
        Statement statement = connection.createStatement();
        //sql
        String sql_select = "select id,content from news;";
        ResultSet resultSet = statement.executeQuery(sql_select);

        //循环取出数据
        while (resultSet.next()){
            int id = resultSet.getInt(1);//获取该行第一列
            String content = resultSet.getString(2);//获取该行第二列
            System.out.println(id + "\t" + content);
        }
        //关闭连接
        resultSet.close();
        statement.close();
        connection.close();
    }
}
