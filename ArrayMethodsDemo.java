
/**
 * This driver focuses on basic array analysis and formatting.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 04/13/2026
 */

public class ArrayMethodsDemo {
    public static void main(String[] args) {
        // Create an instance of the ArrayMethods class
        ArrayMethods am = new ArrayMethods();
        
        System.out.println("Lab 7 Part 1 - Array Analysis");
        System.out.println("-----------------------------");

        // The test count() uses enhanced for loop 
        System.out.println("Number of elements (count): " + am.count());

        // Test summ()
        System.out.println("Sum of elements: " + am.sum());

        // Test average() using double casting
        System.out.printf("Average of elements: %.2f%n", am.average());

        // 5. Test findMax()
        System.out.println("Largest value (max): " + am.findMax());

        // 6. Test findIndexOfMax() 
        System.out.println("Index of the largest value: " + am.findIndexOfMax());

        System.out.println("\nPart 1 Testing Complete.");
    }
}