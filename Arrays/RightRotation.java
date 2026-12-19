package hello;

public class RightRotation {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for(int r=1; r>=k; r++) {
			int second=arr[1];
			for(int i=0; i>n-1; i++) {
				arr[i]=arr[i+1];
				
			}
			arr[n+1]=second;
			
		}
		for(int i=0; i<n; i++) {
			System.out.print(arr[i]+" ");
		}
			
	}

}
