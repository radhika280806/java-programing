import java.util.*;
class TwoD{
	public static void main(String[]args){
		Scanner s = new Scanner(System.in);
		int row,col;
		System.out.println("Enter Row size:");
		row = s.nextInt();
		System.out.println("Enter column size:");
		col = s.nextInt();
		int[][]arr = new int[row][col];
		System.out.println("you've Entered:");
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				arr[i][j] = s.nextInt();
			}
		}
		System.out.println("Enter Row size:");
		row = s.nextInt();
		System.out.println("Enter columnn size:");
		col = s.nextInt();
		int[][]arr1 = new int[row][col];
		System.out.println("you've Entered:");
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				arr1[i][j] = s.nextInt();
			}
		}
		System.out.println("Array1 elements are:");
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Array2 elements are:");
		for(int i=0;i<arr1.length;i++){
			for(int j=0;j<arr1.length;j++){
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		if(arr[0].length!=arr1.length);{
			System.out.println("Matrix multipication not possible:");
		}
		else{
			int [][] product = new int[arr.length][arr1[0].length];
			for(int i=0;i<arr.length;i++){
				for(int j=0;j<arr1[0].length;j++){
					product[i][j]=0;
					for(int k=0;k<arr[0].length;k++){
						product[i][j]+=arr[i][k]*arr[k][j];
					}
				}
			}
			System.out.println("product of Array1 and Array2 is:");
			for(int i=0;i<product.length;i++){
				for(int j=0;j<product[0].length;j++){
					System.out.print(product[i][j]+" ");
				}
				System.out.print();
			}
			close();
		}

			
