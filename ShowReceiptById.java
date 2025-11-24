/**
 * 履歴表示機能本体
 * receiptIDをもとに、過去の注文情報をmenuと結合して表示する
 * @author Akito Yamashita
 */
import java.sql.*;
import java.util.Scanner;

public class ShowReceiptById extends AbstractExecuter {
    private int receiptId;

    @Override
    public void preQuery() {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" 確認したい伝票番号を入力してください: ");
        receiptId = Integer.parseInt(scanner.nextLine());
    }

    @Override
    public String getSQLtemplate() {
        return "SELECT(SELECT name FROM menu WHERE ID = p.menuID) AS name, " +
       "p.quantity, " +
       "(SELECT price FROM menu WHERE ID = p.menuID) AS price " +
       "FROM previous_order p " +
       "WHERE p.receiptID = ?";

    }

    @Override
    public void setQuery(PreparedStatement st) throws SQLException {
        st.setInt(1, receiptId);
    }

    @Override
    public void showResult(ResultSet r) {
        int total = 0;
        System.out.println("\n====== 伝票番号: " + receiptId + " の履歴 ======");
        try {
            while (r.next()) {
                String name = r.getString("name");
                int qty = r.getInt("quantity");
                int price = r.getInt("price");
                int sub = qty * price;
                total += sub;
                System.out.printf("- %-10s × %d : %d円\n", name, qty, sub);
            }
            System.out.println("------------------------------");
            System.out.printf("%-18s %6d円\n", "合計", total);
        } catch (SQLException e) {
            System.out.println("表示中にエラーが発生しました: " + e.getMessage());
        }
    }
}
