package jdbc;

import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class jdbc01 {
    public static void main(String[] args) throws SQLException {
        //jar引入

        //注册驱动
        Driver driver = new Driver();

        //得到连接
//        jdbc:mysql://ip地址:端口/数据库名
        String url = "jdbc:mysql://localhost:3306/xzy_db02";
        Properties properties = new Properties();
        properties.setProperty("user","root");
        properties.setProperty("password","xzy");

        Connection connect = driver.connect(url, properties);
        //执行sql
        String sql = "insert into actor values(null,'刘德华','男','1970-11-11','110')";
        Statement statement = connect.createStatement();
        int rows = statement.executeUpdate(sql);//返回影响行数
        System.out.println(rows > 0 ? "成功":"失败");
        //关闭连接资源
        statement.close();
        connect.close();
    }
}
