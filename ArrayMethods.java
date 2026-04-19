
/**
 * This ArrayMethods class focuses on basic array analysis and statistics.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 04/13/2026
 */
import java.util.Arrays;
public class ArrayMethods {

    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Returns the number of values in the array using an enhanced for loop with a simple 
     * accumulator.
     */
    public int count() {
        int totalElements = 0;
        for (int value : myArray) { 
            totalElements++;
        }
        return totalElements;
    }

    /**
     * Returns the sum of the values in the array. 
     */
    public int sum() {
        int totalSum = 0;
        for (int value : myArray) {
            totalSum += value;
        }
        return totalSum;
    }

    /**
     * Returns the average of the array as a double. 
     * Casts the sum to double for precision. 
     * @return average value of myArray
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Returns the value of the largest integer in the array.
     * @return the maximum integer in myArray
     */
    public int findMax() {
        int max = myArray[0]; 
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i]; 
            }
        }
        return max;
    }
    
    /**
     * Returns the index of the value of the largest integer in the array.
     */
   public int findIndexOfMax() {
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > myArray[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * Prints an int array
     */
    public void print(int[] inArray) {
        System.out.print("{"); 
        int i;
        for (i = 0; i < inArray.length - 1; i++) { 
            System.out.print(inArray[i] + ", "); 
        }
        if (inArray.length > 0) { 
            System.out.print(inArray[i]); 
        }
        System.out.println("}"); 
    }
}