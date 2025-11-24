/**
 * 履歴表示の起点
 * ShowReceiptByIdを実行して、履歴を表示する
 * @author Akito Yamashita
 */
import java.sql.Connection;

public class HistoryViewer {
    public static void show(Connection conn) {
        new ShowReceiptById().run();  // AbstractExecuterに任せる
    }
}
