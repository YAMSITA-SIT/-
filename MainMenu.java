import java.util.*;
import java.sql.*;              // ★ OrderEditorを呼ぶときにConnectionを使う

public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("==== メインメニュー ====");
            System.out.println("1. 店舗ごとの売上を確認する");
            System.out.println("2. 注文を開始する");
            System.out.println("3. 注文を編集・キャンセルする");   // ★ 追加
            System.out.println("4. アプリを終了する");             // ★ 番号ずらす
            System.out.print("\n選択肢を入力 (1 / 2 / 3 / 4): ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("4")) {                // ★ 4 で終了
                System.out.println("アプリを終了します。");
                break;
            }

            switch (choice) {
                case "1":
                    SalesViewer.show();
                    break;
                case "2":
                    OrderRegisterApp.run();
                    break;
                case "3":                           // ★ ここで編集メニューへ
                    try (Connection conn = Sushi_info.getConnection()) {
                        OrderEditor.edit(conn);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                default:
                    System.out.println("無効な選択肢です。1〜4 のいずれかを入力してください。\n");
            }
        }
    }
}
