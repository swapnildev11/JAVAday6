package Sep28;
import java.util.Scanner;
public class FindMINAndMAX {
    public static void FindMaximum(int arr[]) {
    	System.out.println("Array Element are :");
    	for(int i=0;i<arr.length;i++) {
    		System.out.print(arr[i]+" ");
    	}
    	int max=arr[0];
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]>max) {
    			max=arr[i];
    		}
    	}
    	System.out.println("Maximum Element Is :"+max);
    }
    public static void FindMinimum(int arr[]) {
    	int mini=arr[0];
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]<mini) {
    			mini=arr[i];
    		}
    	}
    	System.out.println("Minimum Elemt Is :"+mini);
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size of Array : ");
		int size=sc.nextInt();
		System.out.println("Enter Array Element : ");
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		FindMaximum(arr);
		FindMinimum(arr);
	
		
	}
}
