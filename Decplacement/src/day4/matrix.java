package day4;

public class matrix {

	public static void main(String[] args) {
		
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
				
//		HORIZONTAL TRAVERSAL	
				
				for(int i=0;i<arr.length;i++) {
					for(int j=0;j<arr[i].length;j++) {
						System.out.print(arr[i][j]+" ");
					}
				}
				
//		VERTICAL TRAVERSAL	
				
				for(int j=0; j<arr[0].length; j++) {
				    for(int i=0; i<arr.length; i++) {
				        System.out.print(arr[i][j]+" ");
				    }
				    System.out.println();
				}
		
//		DIAGONAL TRAVERSAL
				
				for(int i=0; i<arr.length; i++) {
				    System.out.print(arr[i][i]+" ");
				}
				
//		SECOND DIAGONAL TRAVERSAL
				
				for(int i=0; i<arr.length; i++) {
				    System.out.print(arr[i][arr.length-1-i]+" ");
				}

		}

}
