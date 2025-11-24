/**
 * 卓番の入力
 * ユーザに数字を入力させて取得する
 * @author Masaki Shibahara
 */
import java.util.Scanner;

public class TableInput {
    public static int input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("卓番号を入力: ");
        return Integer.parseInt(scanner.nextLine());
    }
}
