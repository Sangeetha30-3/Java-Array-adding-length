package arraypractice;

public class DecendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int array[]= {23,34,45,57,42,76,79};
    int rowsize=array.length;
    
    for(int i=0;i<rowsize;i++)
    {
    	int temp=0;
    	for(int j=i+1;j<rowsize;j++)
    	{
    		if(array[i]<array[j])
    		{
    			temp=array[i];
    			array[i]=array[j];
    			array[j]=temp;
    		}
    	}
    	System.out.println(array[i]);
    }
    }

}
