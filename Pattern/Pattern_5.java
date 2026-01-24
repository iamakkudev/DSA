//         *
//       * * *
//     * * * * *
//   * * * * * * *
// * * * * * * * * *
//   * * * * * * *
//     * * * * *
//       * * *
//         *

public class Pattern_5{
    static void starDiamondPattern(){


        for (int i = 0; i < 5; i++) {

            for (int j = 0; j <= 7-(i*2); j++) {  // 8 6 4 2 0
                System.out.print(" ");
            }

            for (int k = 0; k <= i*2; k++) { // 1 3 5 7 9
                System.out.print("* ");
            }

            System.out.println();
        }

        for (int i = 1; i < 5; i++) {

            for (int k = 0; k < i*2; k++) { // 0 2 4 6 8
                System.out.print(" ");
            }

            for (int j = 0; j <= 8-(i*2); j++) {  // 9 7 5 3 1
                System.out.print("* ");
            }

            System.out.println();
        }
    }
    public static void main(String[] args){
        starDiamondPattern();
    }
}
