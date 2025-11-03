package arraypractice;

import java.util.Arrays;

public class RightRotate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,5};
		int k=2;
		int n=a.length;
		for(int i=0;i<k;i++)
		{
			int last=a[n-1];
			for(int j=n-1;j>0;j--)
			{
				a[j]=a[j-1];
			}
			a[0]=last;
		
		System.out.println("After Rotate :" +Arrays.toString(a));
		}
}
}
