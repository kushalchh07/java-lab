public class LargestAndSmallest {
    public static void main(String[] args) {
        int[] numbers = {41, 22, 31, 25, 98, 7, 3};

        int largest = numbers[0];
        int smallest = numbers[0];
        for (int num : numbers) {
            if (num > largest) {
                largest = num;  
            }
            if (num < smallest) {
                smallest = num; 
            }
        }

        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);
    }
}
