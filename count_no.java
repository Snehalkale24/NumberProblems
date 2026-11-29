// public class count_no
// {
// 	public static void count(int no)
// 	{
// 		int count=0;
// 		while(no>0)
// 		{
//             no=no/10;
//             count++;
// 		}
// 		System.out.println("no of digit:"+count);
// 	}
// 	public static void main(String args[])
// 	{
// 		count(12345);
// 	}
// }


import java.util.*;
public class count_no{
	public static void count(int no)
	{
		int count=0;
		while(no>0)
		{
			no=no/10;
			count++;
		}
		System.out.println("no of digit:"+count);
	}
	public static void main(String args[])
	{
		count(12345);
	}
}