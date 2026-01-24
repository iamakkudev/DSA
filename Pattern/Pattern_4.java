// * * * * * * * * *
//   * * * * * * *
//     * * * * *
//       * * *
//         *

public class Pattern_4{
    static void starDownTranglePattern(){
        for (int i = 0; i < 5; i++) {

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
        starDownTranglePattern();
    }
}
