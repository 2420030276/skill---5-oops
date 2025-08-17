package skill5;

import java.util.Scanner;

public class searchforavalueandcount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();
	
int[] arr = new int[n];
System.out.println("Enter " + n + " elements:");
for(int i = 0; i<n; i++) {
	arr[i] = sc.nextInt();
}

System.out.print("Enter value to search:");
int search = sc.nextInt();
int count = 0;

for(int i = 0; i<n; i++) {
	if(arr[i] == search) {
		count++;
	}
}

System.out.println(search + " is present " + count + " time(s) in the array.");
sc.close();
}
}