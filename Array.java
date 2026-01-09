package PremitiveDataType;

public class Array {
          public static void main(String[] args) {

		        // 1. Declare and initialize array
		        int[] arr = {10, 25, 30, 5, 45, 60};

		        System.out.println("Array Elements:");
		        for (int i = 0; i < arr.length; i++) {
		            System.out.print(arr[i] + " ");
		        }

		        // 2. Find largest and smallest
		        int largest = arr[0];
		        int smallest = arr[0];

		        for (int i = 1; i < arr.length; i++) {
		            if (arr[i] > largest) {
		                largest = arr[i];
		            }
		            if (arr[i] < smallest) {
		                smallest = arr[i];
		            }
		        }

		        System.out.println("\nLargest Element: " + largest);
		        System.out.println("Smallest Element: " + smallest);

		        // 3. Find sum and average
		        int sum = 0;
		        for (int i = 0; i < arr.length; i++) {
		            sum += arr[i];
		        }
		        double average = (double) sum / arr.length;

		        System.out.println("Sum of Elements: " + sum);
		        System.out.println("Average of Elements: " + average);

		        // 4. Reverse the array
		        System.out.println("Reversed Array:");
		        for (int i = arr.length - 1; i >= 0; i--) {
		            System.out.print(arr[i] + " ");
		        }

		        // 5. Count even and odd numbers
		        int evenCount = 0;
		        int oddCount = 0;

		        for (int i = 0; i < arr.length; i++) {
		            if (arr[i] % 2 == 0) {
		                evenCount++;
		            } else {
		                oddCount++;
		            }
		        }

		        System.out.println("\nEven Numbers Count: " + evenCount);
		        System.out.println("Odd Numbers Count: " + oddCount);
	 }
		

}


