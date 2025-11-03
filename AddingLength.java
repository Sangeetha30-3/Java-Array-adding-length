package arraypractice;

public class AddingLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[]= {1,2,3};
		int length=array.length;
		for(int aa:array)
		{
			System.out.println(aa);
		}
		int element=4;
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
