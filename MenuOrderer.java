/**
 * 注文の受付処理を担当するクラス
 * ユーザが入力した商品名からmenuテーブルを検索し、該当する商品IDと価格を取得
 * 数量を入力させ、OrderDataに商品ID,数量,名前,価格を保存
 * checkと入力するまで注文を繰り返す
 * @author Masaki Shibahara
 */
import java.sql.*;
import java.util.*;

public class MenuOrderer {
    public static OrderData order(Connection conn) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        OrderData data = new OrderData();

        while (true) {
            System.out.print("商品名またはメニューIDを入力（checkで終了）: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("check")) break;

            PreparedStatement ps;
            if (input.matches("\\d+")) {
                // 数字ならIDで検索
                ps = conn.prepareStatement("SELECT ID, name, price FROM menu WHERE ID = ?");
                ps.setInt(1, Integer.parseInt(input));
            } else {
                // 文字列なら名前で検索
                ps = conn.prepareStatement("SELECT ID, name, price FROM menu WHERE name = ?");
                ps.setString(1, input);
            }

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("name");
                int price = rs.getInt("price");

                data.nameMap.put(id, name);
                data.priceMap.put(id, price);

                System.out.print("数量: ");
                int qty = Integer.parseInt(scanner.nextLine());
                data.orderMap.put(id, qty);
            } else {
                System.out.println(" メニューが見つかりませんでした。\n");
            }

            rs.close();
            ps.close();
        }

        return data;
    }
}
