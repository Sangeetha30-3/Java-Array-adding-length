package arraypractice;

public class OddEvenNumberDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int array[]= {1,2,3,4,5};
     int size=array.length-1;
     int count=0;
     for(int i=0;i<=size;i++)
     {
    	 if(array[i]%2==0)
    	 {
    		 System.out.println("Count Even Number" + array[i]);
    		
    		 // System.out.println(count);
    		 
    	 }
    	 else
    	 {
    		  System.out.println("Count Odd Number" + array[i]);
    	 }
    	 }
     
	 
 
	}

		}


