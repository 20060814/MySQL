import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCUtilsDruid_use {
    @Test
    public void testSelect() {
        System.out.println("使用druid方式");
        //得到连接
        Connection connection = null;
        //组织sql
        String sql = "select * from actor ";
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        //创建preparedStatement对象
        try {
            connection = JDBCUtilsByDruid.getConnection();
            System.out.println("运行类型:" +connection.getClass());
            preparedStatement = connection.prepareStatement(sql);
            //执行
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                int id = resultSet.getInt("id");
                String sex = resultSet.getString("sex");
                String borndate = resultSet.getString("borndate");
                String phone = resultSet.getString("phone");
                System.out.println(id + "\t" + name + "\t" + sex + "\t" + borndate + "\t" + phone);
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        } finally {
            JDBCUtilsByDruid.close(resultSet, preparedStatement, connection);
        }
    }

    @Test
    public void testDML() {
        //得到连接
        Connection connection = null;
        //组织sql
        String sql = "update actor set name = ? where id = ?";
        PreparedStatement preparedStatement = null;
        //创建preparedStatement对象
        try {
            connection = JDBCUtilsByDruid.getConnection();
            preparedStatement = connection.prepareStatement(sql);
            //给占位符赋值
            preparedStatement.setString(1, "周星驰");
            preparedStatement.setInt(2, 2);
            //执行
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        } finally {
            JDBCUtilsByDruid.close(null, preparedStatement, connection);
        }
    }
}
