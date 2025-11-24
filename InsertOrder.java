import java.sql.*;
import java.util.Map;   // or  import java.util.*;

class InsertOrder {
    public static void insert(Connection conn, int receiptID, int storeID,
                              Map<Integer, Integer> orderMap) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO previous_order(receiptID, storeID, menuID, quantity) " +
            "VALUES (?, ?, ?, ?)"
        );
        for (Map.Entry<Integer, Integer> entry : orderMap.entrySet()) {
            ps.setInt(1, receiptID);
            ps.setInt(2, storeID);
            ps.setInt(3, entry.getKey());      // menuID
            ps.setInt(4, entry.getValue());    // quantity
            ps.executeUpdate();
        }
        ps.close();
    }
}
