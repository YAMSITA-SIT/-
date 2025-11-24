/**
 * メニュー一覧を表示
 * menuテーブルから商品名と価格を取得して表示する
 * @author Tamaki Ohashi
 */
import java.sql.*;

public class MenuDisplayer {
    public static void show(Connection conn) throws SQLException {
        System.out.println("\n===  メニュー一覧 ===");
        PreparedStatement ps = conn.prepareStatement("SELECT ID, name, price FROM menu");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.printf("- %d %-10s : %d円\n", rs.getInt("ID"), rs.getString("name"), rs.getInt("price"));
        }
        rs.close();
        ps.close();
    }
}
