package arraypractice;

public class DuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int array[]= {1,2,3,4,5,1,2};
 int rowsize=array.length-1; 
  
   for (int i=0;i<=rowsize;i++)
   {
	   for (int j=i+1;j<=rowsize;j++)
	   {
		   if(array[i]==array[j])
		   {
	   System.out.println(array[i]);   
	   }
	   }
   }
   
   
	}
}

	
		
	


