/**
 * 店舗選択画面を担当
 * restaurantテーブルから一覧を取得し、ユーザーに選ばせる
 * @author Masaki Shibahara
 */
import java.sql.*;
import java.util.*;

public class StoreSelector {
    public static StoreInfo select(Connection conn) throws SQLException {
       PreparedStatement ps = conn.prepareStatement("SELECT ID, name, address FROM restaurant");
        ResultSet rs = ps.executeQuery();
        Map<Integer, StoreInfo> storeMap = new HashMap<>();

        System.out.println("店舗を選んでください:");
        while (rs.next()) {
            int id = rs.getInt("ID");
            String name = rs.getString("name");
            String address = rs.getString("address");
            storeMap.put(id, new StoreInfo(id, name, address));
            System.out.printf("- %d: %s (%s)\n", id, name, address);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("店舗IDを入力: ");
        int selected = Integer.parseInt(scanner.nextLine());

        return storeMap.get(selected);
    }
}
