package test;

public class LottoGenerator {
    public static void main(String[] args) {
        int[] lotto = new int[6];

        System.out.print("로또 번호: ");

        for (int i = 0; i < lotto.length; i++) {
            int num;
            boolean duplicated;

            do {
                num = (int) (Math.random() * 45 + 1);
                duplicated = false;

                for (int j = 0; j < i; j++) {
                    if (lotto[j] == num) {
                        duplicated = true;
                        break;
                    }
                }
            } while (duplicated);

            lotto[i] = num;
            System.out.print(num + " ");
        }
    }
}