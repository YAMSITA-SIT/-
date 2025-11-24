import java.sql.*;
import java.util.Scanner;

public class OrderEditor {

    public static void edit(Connection conn) throws SQLException {
        Scanner sc = new Scanner(System.in);

        System.out.print("編集したい伝票番号を入力: ");
        int receiptId = Integer.parseInt(sc.nextLine());

        while (true) {
            System.out.println("\n=== 注文編集メニュー ===");
            System.out.println("1. 個別商品の数量を変更");
            System.out.println("2. 個別商品の注文をキャンセル");
            System.out.println("3. 伝票全体をキャンセル");
            System.out.println("4. 終了");
            System.out.print("番号を入力: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("4")) break;

            switch (choice) {
                case "1": // UPDATE
                    System.out.print("メニューID: ");
                    int menuId1 = Integer.parseInt(sc.nextLine());
                    System.out.print("新しい数量: ");
                    int newQty = Integer.parseInt(sc.nextLine());

                    try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE previous_order SET quantity = ? " +
                        "WHERE receiptID = ? AND menuID = ?")) {
                        ps.setInt(1, newQty);
                        ps.setInt(2, receiptId);
                        ps.setInt(3, menuId1);
                        ps.executeUpdate();
                    }
                    System.out.println("数量を更新しました。");
                    break;

                case "2": // DELETE 1つだけ
                    System.out.print("メニューID: ");
                    int menuId2 = Integer.parseInt(sc.nextLine());

                    try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM previous_order " +
                        "WHERE receiptID = ? AND menuID = ?")) {
                        ps.setInt(1, receiptId);
                        ps.setInt(2, menuId2);
                        ps.executeUpdate();
                    }
                    System.out.println("その商品の注文をキャンセルしました。");
                    break;

                case "3": // DELETE 伝票全体
                    try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM previous_order WHERE receiptID = ?")) {
                        ps.setInt(1, receiptId);
                        ps.executeUpdate();
                    }
                    System.out.println("伝票全体をキャンセルしました。");
                    break;

                default:
                    System.out.println("1〜4の番号を入力してください。");
            }
        }
    }
}
