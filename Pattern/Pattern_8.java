// A
// A B
// A B C
// A B C D
// A B C D E

public class Pattern_8{
    static void incLetterPattern(int N){


        for (int i = 0; i < N; i++) {
            for (char j = 0; j <= i; j++) {

                System.out.print((char)('A'+j)+" ");
            }

            System.out.println();


        }
    }
    public static void main(String[] args){
        incLetterPattern(5);
    }
}
