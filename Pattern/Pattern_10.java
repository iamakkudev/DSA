// E
// D E
// C D E
// B C D E
// A B C D E

public class Pattern_10{
    static void incNumPattern(int N){

        for (int i = 0; i < N; i++) {
            char letter = (char)('E' - i);
            for (int j = 0 ; j <= i; j++) {

                System.out.print((char)(letter + j)+" ");
            }

            System.out.println();
        }
    }
    public static void main(String[] args){
        incNumPattern(5);
    }
}
