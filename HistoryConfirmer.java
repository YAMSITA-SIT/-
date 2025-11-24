/**
 * 履歴を表示するかどうかを確認するクラス
 * yes/noの入力を受けて、結果を返す
 * @author Tamaki Ohashi
 */
import java.util.Scanner;

public class HistoryConfirmer {
    public static boolean ask() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\n 履歴を確認しますか？（yes/no）: ");
        return scanner.nextLine().trim().equalsIgnoreCase("yes");
    }
}
