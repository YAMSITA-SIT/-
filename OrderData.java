/**
 * 注文データの一時保存用
 * 商品IDに対して、数量・名前・価格を保持するためのマップを持つ
 * @author Masaki Shibahara
 */
import java.util.*;

public class OrderData {
    /**
     * menuID → quantity
     * 商品IDとその注文数を保持（例: 101 → 2）
     */
    public Map<Integer, Integer> orderMap = new LinkedHashMap<>();

    /**
     * menuID → name
     * 商品IDと商品名を対応づけて保持（例: 101 → "サーモン"）
     */
    public Map<Integer, String> nameMap = new HashMap<>();

    /**
     * menuID → price
     * 商品IDとその単価を保持（例: 101 → 150）
     */
    public Map<Integer, Integer> priceMap = new HashMap<>();
}