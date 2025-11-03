package arraypractice;

public class AddingLength1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[]= {11,12,13,14};
		int length=array.length;
		for(int aa:array)
		{
		System.out.println(aa);	
		}
		int element = 15;
		int newarray[]=new int[length+1];
		for(int i=0;i<=length-1;i++)
		{
			newarray[i]=array[i];
		}
		newarray[length]=element;
		for(int aa:newarray)
		{
			System.out.println(aa);
		}

	}

}
