// 0 0 0 0 0 0 0                                          |        4 4 4 4 4 4 4
// 0 1 1 1 1 1 0                                          |        4 3 3 3 3 3 4
// 0 1 2 2 2 1 0                                          | invert 4 3 2 2 2 3 4
// 0 1 2 3 2 1 0      min(top,bottom,left,right)          | -->    4 3 2 1 2 3 4
// 0 1 2 2 []1 0 ---> what will be there ?                | high   4 3 2 2 2 3 4
// 0 1 1 1 1 1 0      -> TO find that we calculate min    |  to    4 3 3 3 3 3 4
// 0 0 0 0 0 0 0         heigth from all sides            |  Low   4 4 4 4 4 4 4


public class Pattern_13 {
    static void spiralNumPattern(int N){
        int n = 2 * N -1 ;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                int top = i; //distance from top at filling index
                int left = j; //distance from left at filling index

                int bottom = n - i-1;  //distance from bottom at filling index
                int right = n - j -1;  //distance from right at filling index

                int minheight = Math.min(Math.min(top, bottom),Math.min(right, left)); //minimum from all side will be at index

                int invertNum = N-minheight; // invert the number to make highest to lowest


                System.out.print(invertNum + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        spiralNumPattern(4);
    }
}
