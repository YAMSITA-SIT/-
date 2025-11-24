/**
 * 注文内容を伝票として表示
 * 店舗情報,卓番,伝票番号,各商品の合計金額などをまとめて表示する
 * @author Tamaki Ohashi
 */
public class ReceiptPrinter {
    public static void print(StoreInfo store, int table, int receiptId, OrderData data) {
        int total = 0;

        System.out.println("\n==============================");
        System.out.println("         ご注文伝票 ");
        System.out.println("==============================");
        System.out.println(" 店舗名: " + store.storeName);
        System.out.println(" 住所: " + store.storeAddress);
        System.out.println(" 卓番: " + table);
        System.out.println(" 伝票番号: " + receiptId);
        System.out.println("----------- 注文内容 -----------");

        for (int id : data.orderMap.keySet()) {
            int qty = data.orderMap.get(id);
            int price = data.priceMap.get(id);
            int sub = qty * price;
            total += sub;
            System.out.printf("- %-10s × %d : %d円\n", data.nameMap.get(id), qty, sub);
        }

        System.out.println("------------------------------");
        System.out.printf("%-18s %6d円\n", "合計", total);
    }
}
