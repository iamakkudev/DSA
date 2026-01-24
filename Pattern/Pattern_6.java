// 1             1
// 1 2         2 1
// 1 2 3     3 2 1
// 1 2 3 4 4 3 2 1

public class Pattern_6{
    static void incDecNumPattern(int N){
        int space = 2*(N-1);

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");
            }
            for (int k = 1; k <= space; k++) {
                System.out.print("  ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j+" ");
            }
            System.out.println();

            space -= 2;
        }
    }
    public static void main(String[] args){
        incDecNumPattern(4);
    }
}
