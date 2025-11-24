/**
 * SQL検索処理のテンプレート
 * DB接続 → SQL実行 → 結果表示までの流れを共通化
 * @author Akito Yamashita
 */
import java.sql.*;

public abstract class AbstractExecuter {
    public abstract String getSQLtemplate();
    public abstract void setQuery(PreparedStatement st) throws SQLException;
    public abstract void showResult(ResultSet r);
    public void preQuery() { }  // 必要に応じてオーバーライド

    public final void run() {
        try (
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost/sushi_info?useSSL=false&characterEncoding=utf8",
                "root", ""
            );
            PreparedStatement st = conn.prepareStatement(getSQLtemplate())
        ) {
            preQuery();
            setQuery(st);
            ResultSet res = st.executeQuery();
            showResult(res);
            res.close();
            st.close();
            conn.close();
        } catch (SQLException se) {
            System.out.println("SQL Error: " + se.getMessage());
        }
    }
}
