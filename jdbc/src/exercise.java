
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class exercise {
    public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
        Properties properties = new Properties();
        properties.load(new FileInputStream("src\\exercise"));
        String driver = properties.getProperty("driver");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");
        String url = properties.getProperty("url");

//        System.out.println(driver);
        String sql_insert = "insert into news values(1,'西安新闻'),(2,'上海新闻'),(3,'北京新闻'),(4,'苏州新闻'),(5,'南京新闻');";
        String sql_update = "update news set content = '渭南新闻' where id = 1;";
        String sql_delete = "delete from news where id = 3;";
        Class.forName(driver);
        Connection connection = DriverManager.getConnection(url, user, password);
        Statement statement = connection.createStatement();
        int rows = statement.executeUpdate(sql_delete);
        System.out.println(rows > 0 ? "成功":"失败");

        statement.close();
        connection.close();

    }
}
