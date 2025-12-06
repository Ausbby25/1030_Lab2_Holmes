import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      
      boolean[] chptList = new boolean[16]; // Valid chapters are 1-15. 1 means include, 0 exclude. Element 0 unused. 
      int includeChpt;
      int i, j;
      boolean anySelected = false;
      
      // Get the chapter selections
      for (i = 1; i <= 15; ++i) {
         includeChpt = scnr.nextInt(); 
         if (includeChpt==1) {
            chptList[i] = true;
            anySelected = true;
         }
         else {
            chptList[i] = false;
         }
      }
      
    if (!anySelected) {
        System.out.println("None ");
        return;
    }
    for (i = 1; i <= 15; ++i) {
        if (chptList[i]) {
            int start = i;
            int end = i;
            j = i;
            while (j < 15 && chptList[j + 1]) {
                end++;
                j++;
            }
        if (end - start >= 2) {
            System.out.print(start + "-" + end + " ");
            i = end;
        } else {
            System.out.print(start + " ");
        }
        }
    }
   System.out.println();

        }
}
        