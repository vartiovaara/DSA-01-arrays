package oy.tol.tra;

public class Algorithms {

   public static <T extends Comparable<T>> void sort(T [] array) {
      Boolean sorted = false;
      while (!sorted) {
         sorted = true;
         for (int i = 0; i < array.length-1; i++) {
            if (array[i].compareTo(array[i+1]) > 0) {
               sorted = false;
               T tmp = array[i+1];
               array[i+1] = array[i];
               array[i] = tmp;
            }
         }
      }
   }
   
   public static <T> void reverse(T [] array) {
      for (int i = 0, j = array.length-1; i < j; i++, j--) {
         T temp = array[i];
         array[i] = array[j];
         array[j] = temp;
      }
   }
}
