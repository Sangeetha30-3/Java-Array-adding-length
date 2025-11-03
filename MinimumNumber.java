package arraypractice;

public class MinimumNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int array[]= {23,45,67,89,0,12};
       int min= array[0];
       for(int i=0;i<array.length;i++)
       {
    	   if(array[i]<min)
    	   {
    		   min=array[i];
    	   }
       
       }
     System.out.println(min);
}
}