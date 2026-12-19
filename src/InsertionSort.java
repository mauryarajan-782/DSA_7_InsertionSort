public class InsertionSort {

	public static void main(String[] args) {
		
		int[] arr = {50, 80, 30, 10, 70, 40, 20, 60};	//10 20 30 40 50 60 70 80  
		
		for(int i=1; i<arr.length; i++) {
			
			int temp = arr[i];
			int j = i-1;
			
			while(j >= 0 && arr[j] > temp) {
				
				arr[j+1] = arr[j];
				j--; 
			}
			arr[j+1] =temp;
		}
		for(int no : arr) {
			System.out.print(no +" ");
		}

	}

}