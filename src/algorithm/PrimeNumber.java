package algorithm;

public class PrimeNumber {
	public static void main(String[] args) {
		// メソッド呼び出し
		primeNumber(25);
	}

	public static void primeNumber(int n) {
		// 配列宣言
		int[] prime = new int[n + 1];
		// 平方根の値を代入（切り捨て）
		int m = (int) Math.sqrt(n);
		// 変数宣言
		int j;
		// 代入回数カウント用変数
		int count = 0;

		// 25までの2〜5の倍数に1を代入（エラトステネスのふるい）
		for (int i = 2; i <= m; i++) {
			j = 2 * i;
			while (j <= n) {
				prime[j] = 1;
				count++;
				j += i;
			}
		}

		// 1を代入した回数を表示
		System.out.println(count);

		// 素数を表示
		for (int i = 2; i < n; i++) {
			if (prime[i] == 0) {
				System.out.println(i);
			}
		}

	}

}
