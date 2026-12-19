package hello;
import java.util.*;

public class removeduplicates {
	public static void main(String[] args) {
        int arr[]= {10,20,10,30,20,40};
        for(int i=0;i<arr.length;i++) {
        	boolean duplicates=false;
        	for(int j=0;j<i;j++) {
        		if(arr[i]==arr[j]) {
        			duplicates=true;
        			break;
        			
        		}
        		
        	}
        	if(duplicates==false) {
        		System.out.print
        		(arr[i]+" ");
        		
        	}
        }

	}
}

