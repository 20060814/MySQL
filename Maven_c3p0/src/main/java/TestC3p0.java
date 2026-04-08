import com.mchange.v2.c3p0.ComboPooledDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class TestC3p0 {
    public static void main(String[] args) {
//         创建连接池对象，会自动读取 resources 下的 c3p0-config.xml
        ComboPooledDataSource dataSource = new ComboPooledDataSource("xzy_c3p0");

        long start = System.currentTimeMillis();
        for (int i = 0; i < 500000; i++) {


            try {
                // 从连接池中获取一个连接
                Connection connection = dataSource.getConnection();
//                System.out.println("✅ 数据库连接成功！连接对象：" + connection);
                // 使用完后归还连接（不是关闭数据库）
                connection.close();
            } catch (SQLException e) {
//                System.err.println("❌ 数据库连接失败！");
                e.fillInStackTrace();
            }

//            Connection connection = JDBCUtils.getConnection();
//            JDBCUtils.close(null,null,connection);
        }
        long end = System.currentTimeMillis();
        System.out.println("c3p0连接数据库5000次耗时:" + (end - start));
//        System.out.println("传统方式连接数据库5000次耗时:" + (end - start));
    }
}
