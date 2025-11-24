import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderSaver {
    public static int save(Connection conn, StoreInfo store, int table,
                           OrderData data) throws SQLException {

        // その店舗に存在する伝票数をカウント
        PreparedStatement ps = conn.prepareStatement(
            "SELECT COUNT(*) FROM (" +
            "  SELECT receiptID FROM previous_order " +
            "  WHERE storeID = ? GROUP BY receiptID" +
            ") AS temp"
        );
        ps.setInt(1, store.storeId);
        ResultSet rs = ps.executeQuery();
        rs.next();
        int receiptId = rs.getInt(1) + 1;   // その店舗での新しい伝票番号
        rs.close();
        ps.close();

        // receiptID, storeID, menuID, quantity を保存
        InsertOrder.insert(conn, receiptId, store.storeId, data.orderMap);

        return receiptId;
    }
}
