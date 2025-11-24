/**
 * データベース接続ユーティリティ
 * getConnection()メソッドでMySQLに接続する処理をまとめている
 * @author Haruto Hishinuma
 */
import java.sql.*;

public class Sushi_info {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost/sushi_info?useSSL=false&characterEncoding=utf8","root", ""
        );
    }
}
