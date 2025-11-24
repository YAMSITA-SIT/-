import java.sql.*;
import java.util.*;

public class SalesViewer {

    // メインの表示メニュー
    public static void show() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 売上確認モード選択 ===");
            System.out.println("1. 全店舗の売上一覧を見る");
            System.out.println("2. 店舗IDを指定して売上を見る");
            System.out.println("3. メニューに戻る");
            System.out.print("\n選択肢を入力 (1 / 2 / 3): ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("3")) {
                System.out.println("メニューに戻ります。\n");
                break;
            }

            switch (choice) {
                case "1":
                    showAll();
                    break;
                case "2":
                    showById();
                    break;
                default:
                    System.out.println("無効な選択肢です。1, 2, 3 のいずれかを入力してください。");
            }
        }
    }

    // 全店舗一覧（合計売上のみ）
    private static void showAll() {
        try (Connection conn = Sushi_info.getConnection()) {
            PreparedStatement storeStmt =
                conn.prepareStatement("SELECT ID, name FROM restaurant ORDER BY ID");
            ResultSet storeRs = storeStmt.executeQuery();

            System.out.println("\n=== 店舗ごとの売上一覧（合計） ===");

            while (storeRs.next()) {
                int storeId = storeRs.getInt("ID");
                String storeName = storeRs.getString("name");

                int total = getSales(conn, storeId, "1=1");

                System.out.printf(
                    "- 店舗ID: %d / 店名: %-10s / 合計売上: %d円\n",
                    storeId, storeName, total
                );
            }

            storeRs.close();
            storeStmt.close();

        } catch (SQLException e) {
            System.out.println("売上一覧表示中にエラーが発生しました: " + e.getMessage());
        }
    }

    // 店舗ID指定で詳細売上（昨日まで / 今日 / 合計）を表示
    private static void showById() {
        try (Connection conn = Sushi_info.getConnection()) {
            // 店舗一覧表示
            PreparedStatement listStmt =
                conn.prepareStatement("SELECT ID, name FROM restaurant ORDER BY ID");
            ResultSet listRs = listStmt.executeQuery();

            System.out.println("\n=== 店舗一覧 ===");
            while (listRs.next()) {
                int id = listRs.getInt("ID");
                String name = listRs.getString("name");
                System.out.printf("- 店舗ID: %d / 店名: %s\n", id, name);
            }
            listRs.close();
            listStmt.close();

            // 入力受付
            Scanner scanner = new Scanner(System.in);
            System.out.print("\n売上を確認したい店舗IDを入力してください: ");
            int storeId = Integer.parseInt(scanner.nextLine());

            // 店舗名確認
            PreparedStatement nameStmt =
                conn.prepareStatement("SELECT name FROM restaurant WHERE ID = ?");
            nameStmt.setInt(1, storeId);
            ResultSet nameRs = nameStmt.executeQuery();

            if (!nameRs.next()) {
                System.out.println("指定された店舗IDは存在しません。");
                return;
            }

            String storeName = nameRs.getString("name");
            nameRs.close();
            nameStmt.close();

            // 売上の取得
            int salesBeforeToday = getSales(conn, storeId, "p.daytime < CURDATE()");
            int salesToday       = getSales(conn, storeId, "DATE(p.daytime) = CURDATE()");
            int salesTotal       = getSales(conn, storeId, "1=1");

            System.out.printf("\n店舗ID: %d / 店名: %s\n", storeId, storeName);
            System.out.printf(" 昨日までの売上　: %d円\n", salesBeforeToday);
            System.out.printf(" 今日の売上　　　: %d円\n", salesToday);
            System.out.printf(" 合計　　　　　　: %d円\n", salesTotal);

        } catch (SQLException e) {
            System.out.println("店舗別売上表示中にエラーが発生しました: " + e.getMessage());
        }
    }

    // 売上取得の共通メソッド（条件式渡す方式）
    private static int getSales(Connection conn, int storeId, String whereCondition)
            throws SQLException {
        String sql =
            "SELECT SUM(p.quantity * (SELECT price FROM menu WHERE ID = p.menuID)) AS total_sales " +
            "FROM previous_order p WHERE p.storeID = ? AND " + whereCondition;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, storeId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total_sales");
            }
        }
        return 0;
    }
}


