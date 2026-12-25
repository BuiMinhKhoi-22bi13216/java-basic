public class MaxMin {
    public static void main(String[] args) {
        int[] score = {12, 5, 8, 20};
        int max = score[0];
        for(int i = 0; i < score.length; i++) {
            if (score[i] > max) {
                max = score[i];
            }
        }
        System.out.println("Max mới là: " + max);

        int min = score[0];
        for(int j = 0; j < score.length; j++) {
            if (score[j] < min) {
                min = score[j];
            }
        }
        System.out.println("Min mới là: " + min);

    }
}
