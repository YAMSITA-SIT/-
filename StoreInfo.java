/**
 * 店舗情報のデータ構造
 * 店舗ID,名前,住所をひとまとめにして管理するクラス
 * @author Haruto Hishinuma
 */
public class StoreInfo {
    public int storeId;
    public String storeName;
    public String storeAddress;

    public StoreInfo(int id, String name, String address) {
        this.storeId = id;
        this.storeName = name;
        this.storeAddress = address;
    }
}
