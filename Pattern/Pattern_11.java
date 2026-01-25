// * * * * * * * * * *
// * * * *     * * * *
// * * *         * * *
// * *             * *
// *                 *
// * *             * *
// * * *         * * *
// * * * *     * * * *
// * * * * * * * * * *



public class Pattern_11 {
    static void invertDiamondPattern(int N){

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N-i; j++) {
                System.out.print("* ");
            }
            for (int j2 = 0; j2 < i*2; j2++) {
                System.out.print("  ");
            }
            for (int k = 0; k < N-i; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        int space = 2*(N-2);

        for (int i = 1; i < N; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            for (int j2 = 0; j2 < space; j2++) {
                System.out.print("  ");
            }
            for (int k = 0; k <= i; k++) {
                System.out.print("* ");
            }

            System.out.println();
            space -= 2;
        }
    }
    public static void main(String[] args) {
        invertDiamondPattern(5);
    }
}
