/**
 * データベースアプリの起動点
 * 全体の流れ(店舗選択、注文、会計、履歴確認)をまとめて実行する
 * @author Tamaki Ohashi
 */

import java.sql.*;
import java.util.*;

public class OrderRegisterApp {
    public static void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 注文受付を開始します ===");
            System.out.println("end を入力すると注文処理を終了し、メインメニューに戻ります。");
            System.out.print("続けるには Enter を押してください（または end を入力）: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("end")) {
                System.out.println("注文処理を終了してメインメニューに戻ります。\n");
                break;
            }

            try (Connection conn = Sushi_info.getConnection()) {
                StoreInfo store = StoreSelector.select(conn);
                int table = TableInput.input();
                MenuDisplayer.show(conn);
                OrderData order = MenuOrderer.order(conn);
                int receiptId = OrderSaver.save(conn, store, table, order);
                ReceiptPrinter.print(store, table, receiptId, order);

                if (PaymentConfirmer.confirm()) {
                    System.out.println(" 支払い完了処理！\n");
                } else {
                    System.out.println(" 支払いは未完了として処理されました");
                }

                if (HistoryConfirmer.ask()) {
                    HistoryViewer.show(conn);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
