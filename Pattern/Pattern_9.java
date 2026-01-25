//         A
//       A B A
//     A B C B A
//   A B C D C B A
// A B C D E D C B A

public class Pattern_9{
    static void letterTranglePattern(int N){
        int space = 2*(N-1);

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < space; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {

                System.out.print((char)('A'+j)+" ");
            }
            for (int j = i-1; j >= 0; j--) {

                System.out.print((char)('A'+j)+" ");
            }

            System.out.println();

            space -= 2;
        }
    }
    public static void main(String[] args){
        letterTranglePattern(5);
    }
}
