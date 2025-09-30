package Sep28;

//Que 7 : Find MIN And MAX Elements From Array
//===============================================
//
//-> Write a java program to find MIN and MAX elements from array.
//
//-> Example :
//
//   Input : {99,2,3,4,5,77,8}
//
//   Output :
//            MIN element of array is : 2
//            MAX element of array is : 99
//
//-> Follow the below given requirments to devlop this program....
//
//
//STEP 1 : Create FindMinMaxOfArray class.
//
//STEP 2 : In FindMinMaxOfArray class create 2 user defined methods like below
//       
//         -> public static int minEle(int arr[]) : this method will return MIN element of array.
//
//         -> public static int maxEle(int arr[]) : this method will return MAX element of array.
//
//STEP 3 : Create main method in same class and follow below steps to perform the operation.
//
//         1) Read the N size of array from user and based on N size create the new array using new keyword.
//
//         2) Read N elements from user and store into the array using loop.
//
//         3) Call above both method and print the MIN and MAX elements.
//             
//
//Conditions :
//------------
//         if N<0 then print message "Error...Negative size"
//         if N==0 then print message "Error...Array size is 0"
//         if array == null then print "Error...Array object is null"
//
//
//TEST CASE 1 :
//-------------
//sample input :  N = -5
//sample output : Error...Negative size
//
//
//TEST CASE 2 :
//-------------
//sample input :  N = 0
//sample output : Error...Array size is 0
//
//
//TEST CASE 3 :
//-------------
//sample input :  N = 5
//                int arr[N];
//                arr[]=null;
//
//sample output : Error...Array object is null
//
//
//TEST CASE 4 :
//-------------
//sample input :  N = 5
//                int arr[N];
//                arr[]= {10,5,6,1,20}
//
//sample output : MIN element of array is : 1
//                MAX element of array is : 20

import java.util.Scanner;

public class FindMINAndMAX {
	public static void FindMaximum(int arr[]) {
		System.out.println("Array Element are :");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("\nMaximum Element Is :" + max);
	}

	public static void FindMinimum(int arr[]) {
		int mini = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < mini) {
				mini = arr[i];
			}
		}
		System.out.println("Minimum Elemt Is :" + mini);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array : ");
		int size = sc.nextInt();
		System.out.println("Enter Array Element : ");
		int arr[] = new int[size];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		FindMaximum(arr);
		FindMinimum(arr);
	}
}
