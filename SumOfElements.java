package arraypractice;

public class SumOfElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int array[]={1,2,3,4,5};
 int size=array.length-1;
 int sum =0;  
         for (int i=0;i<=size;i++)
       {
        	sum = sum+array[i];
        	//sum += array[i];
 		   System.out.println(array[i]);
	   }
	       System.out.println("Sum of Elements" + sum);

	}
}
