/**
 * 支払い確認
 * yes/noの入力を受け付けて、支払いが完了したかを判断する
 * @author Tamaki Ohashi
 */
import java.util.Scanner;

public class PaymentConfirmer {
    public static boolean confirm() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\n お会計は完了しましたか？（yes/no）: ");
        return scanner.nextLine().trim().equalsIgnoreCase("yes");
    }
}
