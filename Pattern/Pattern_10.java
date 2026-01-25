// E
// D E
// C D E
// B C D E
// A B C D E

public class Pattern_10{
    static void backIncLetterPattern(int N){

        for (int i = 0; i < N; i++) {
            char letter = (char)('A' + N - i -1);
            for (int j = 0 ; j <= i; j++) {

                System.out.print((char)(letter + j)+" ");
            }

            System.out.println();
        }
    }
    public static void main(String[] args){
        backIncLetterPattern(5);
    }
}
