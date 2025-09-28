package Sep28;
//{10,5,6,1,20,1}
//Que 6 : Search Element In Array
//===============================
//
//-> Write a java program to search given element is present in array or not.
//
//-> Example :
//
//   Input : {10,5,6,1,20,1}
//           given element = 1
//
//   Output : 1 is present at index number 3
//            1 is present at index number 5
//
//-> Follow the below given requirments To devlop this program .....
//
//
//STEP 1 : Create SearchElementInArray class.
//
//STEP 2 : In SearchElementInArray class create one user defined methods like below
//       
//         -> public static void searchElement(int arr[] , int ele) : this method will check given element is present or not in array and
//                                                                    will print appropriate message
//
//STEP 3 : Create main method in same class and follow below steps to perform the operation.
//
//         1) Read the N size of array from user and based on N size create the new array using new keyword.
//
//         2) Read N elements from user and store into the array using loop.
//
//         3) Call above method and print the result.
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
//                ele = 100
//
//sample output : 100 is not present in array
//
//
//TEST CASE 5 :
//-------------
//sample input :  N = 6
//                int arr[N];
//                arr[]= {10,5,6,1,20,1}
//                ele = 1
//
//sample output : 1 is present at index number 3
//                1 is present at index number 5

import java.util.Scanner;
public class SearchElement {
	public static void searchElement(int arr[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Array Element : ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
		System.out.println("Enter the Search Element : ");
		int search=sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==search) {
				System.out.println(arr[i]+" is present at index number "+i);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Size of Array : ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Element of Array : ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		searchElement(arr);
		
	}

}
