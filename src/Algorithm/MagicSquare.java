package Algorithm;

public class MagicSquare {
	public static void main(String[] args) {
		magicSquare(5);
	}

	public static void magicSquare(int n) {
		int[][] square = new int[6][6];
		int i = 1;
		int j = (n + 1) / 2;

		for (int k = 2; k <= (n * n); k++) {
			if ((k % n) == 1) {
				i += 1;
			} else {
				i -= 1;
				j += 1;
			}
			if (i < 1) {
				i = n;
			}
			if (j > n) {
				j = 1;
			}
			square[i][j] = k;
			System.out.println(square[i][j]);
		}
		for (int[] row : square) {
			for (int value : row) {
				System.out.println(value);
			}
		}
	}

}
