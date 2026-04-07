package jdbc;

import com.mysql.cj.jdbc.Driver;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JdbcConn {
    public static void main(String[] args) throws SQLException {
        //1
        Driver driver = new Driver();
        String url = "jdbc:mysql://localhost:3306/xzy_db02";
        Properties properties = new Properties();
        properties.setProperty("user","root");
        properties.setProperty("password","xzy");
        Connection connect = driver.connect(url, properties);
        System.out.println(connect);
    }
    //2

    public void connect02() throws ClassNotFoundException, InstantiationException, IllegalAccessException, SQLException, NoSuchMethodException, InvocationTargetException {
        //使用反射加载driver类,动态加载，减少依赖性
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");
        Driver driver = (Driver)aClass.getDeclaredConstructor().newInstance();
        String url = "jdbc:mysql://localhost:3306/xzy_db02";
        Properties properties = new Properties();
        properties.setProperty("user","root");
        properties.setProperty("password","xzy");
        Connection connect = driver.connect(url, properties);
        System.out.println(connect);
    }
    //3  DriverManager

    public void connect03() throws NoSuchMethodException, ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException, SQLException {
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");
        Driver driver = (Driver)aClass.getDeclaredConstructor().newInstance();
        String url = "jdbc:mysql://localhost:3306/xzy_db02";
        String user = "root";
        String password = "xzy";

        DriverManager.registerDriver(driver);
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println(connection);
    }
    //4
    @Test
    public void connect04() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");//可不写
        String url = "jdbc:mysql://localhost:3306/xzy_db02";
        String user = "root";
        String password = "xzy";
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println(connection);
    }
    //5 改进4
  @Test
    public  void connect05() throws IOException, SQLException, ClassNotFoundException {
        //通过properties对象获取配置文件信息
        Properties properties = new Properties();
        properties.load(new FileInputStream("src\\mysql.properties"));
//        mysql.properties.load(ClassLoader.getSystemResourceAsStream("mysql.mysql.properties"));
        //获取相关的值
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String driver = properties.getProperty("driver");
        String url = properties.getProperty("url");

        System.out.println(password);;

        Class.forName(driver);//内部自动进行了驱动加载
//        Driver driver = new com.mysql.cj.jdbc.Driver();
//        DriverManager.registerDriver(driver);
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println(connection);
    }
}




//package jdbc;
//
//import com.mysql.cj.jdbc.Driver;
//import org.junit.Test;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.util.Properties;
//
//public class JdbcConn {
//
//    @Test
//    public void connect05() throws IOException, ClassNotFoundException, SQLException {
//        Properties mysql.properties = new Properties();
//        mysql.properties.load(ClassLoader.getSystemResourceAsStream("mysql.mysql.properties"));
//
//        String user = mysql.properties.getProperty("user");
//        String password = mysql.properties.getProperty("password");
//        String url = mysql.properties.getProperty("url");
//        String driver = mysql.properties.getProperty("driver");
//
//        System.out.println("读取到的 user: " + user);
//        System.out.println("读取到的 password: " + password);
//        System.out.println("读取到的 url: " + url);
//
//        // 关键：强制加载并初始化驱动类，触发静态代码块
//        Class.forName(driver, true, Thread.currentThread().getContextClassLoader());
//
//        // 直接获取连接，不再手动注册
//        Connection connection = DriverManager.getConnection(url, user, password);
//        System.out.println("✅ 连接成功！对象：" + connection);
//    }
//}