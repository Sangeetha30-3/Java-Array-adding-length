package arraypractice;

public class MaximumNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              int array[]= {23,43,5,6,8,2,102,324};
              int rowsize=array.length;
              int max=array[0];
              for(int i=0;i<rowsize;i++)
              {
            	  if(array[i]>max)
            	  {
            		  max=array[i];
            	  }
              }
              System.out.println(max);
	}

}
