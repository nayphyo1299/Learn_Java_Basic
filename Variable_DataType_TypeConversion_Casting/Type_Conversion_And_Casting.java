public class Type_Conversion_And_Casting{
	public static void main(String[] arg){

		//1. implicit conversion    -> smaller data to larger data
		//2. explicit conversion    -> larger data to smaller data

		//*** 1. implicit conversion ***

		int num = 10;
		double result = num;
		System.out.println("Implicit : "+ result);

		//2.*** 2. explicit conversion ***
		double num1 = 20.8;
		int result1 = (int)num;
		System.out.println("Explicit : "+ result);

		System.out.println("Result : "+5/2);
	}
}