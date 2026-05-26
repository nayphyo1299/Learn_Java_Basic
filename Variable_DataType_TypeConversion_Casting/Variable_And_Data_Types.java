class Variable_And_Data_Types{
	public static void main(String[] args){

		// variable is a container used to store data(values).

		 int age = 10;

		// int is Data Type
		// age is variable
		// 10  is value 


		// data type defines what kinds of data a variable can store.
		// 1. primitive data type        => value ကို တိုက်ရိုက် သိမ်းတယ်
		// 2. non - primitive data type  => reference (address) ကို သိမ်းတယ်


	// **** 1. primitive data type (8) types ****

		// 01. byte    	-> range from -128 to 127
		// 02. short   	-> range from -32768 to 32767
		// 03. int 		-> range from -2 power 31 to 2 power 31 -1 
		// 04. long     -> range from -2 power 61 to 2 power 61 -1
		// 05. float 	-> 4 bytes
		// 06. double   -> 8 bytes
		// 07. char   	-> 2 bytes ,character ('A')
		// 08. boolean  -> 1 bit , (true, false)  


		 byte byteData = 100;
		 short shortData = 1000;
		 int  intData = -2147483648;
		 long longData = -9223372036854775808L;
		 float floatData = 3.14f;
		 double doubleData = 19.99;
		 char  charData = 'A';
		 boolean booleanData = true;

		System.out.println("***Primitive Data Types***");
		System.out.println("============================");
		System.out.println("byteData = " + byteData);
        System.out.println("shortData = " + shortData);
        System.out.println("intData = " + intData);
        System.out.println("longData = " + longData);
        System.out.println("floatData = " + floatData);
        System.out.println("doubleData = " + doubleData);
        System.out.println("charData = " + charData);
        System.out.println("booleanData = " + booleanData);

    // 2. **** non-primitive data type (3) types ****

        // 01.String
        // 02.Arrays
        // 03.object

        String nameData = "Nay Phyo Wai";
        int[] arrayData= {1,2,3,4};
        Student studentObjectData = new Student();

        System.out.println("***Non-Primitive Data Types***");
		System.out.println("============================");
		System.out.println("NameData : "+ nameData);
		System.out.println("ArraysData : "+ arrayData);
		System.out.println("studentObjectData : "+ studentObjectData);

	}
}
class Student{};

// my error 1. Variable_And_Data_Types.java:58: error: non-static variable this cannot be referenced from a static context
//      Student studentObjectData = new Student();   => static (main method) ထဲကနေ non-static class/object ကို တိုက်ရိုက်အသုံးပြုလို့မရဘူး

// my error 2. error: invalid flag: Variable_And_Data_Types.java;
//     Usage: javac <options> <source files>
//     use --help for a list of possible options  	=> javac command မှာ ; ထည့်ထားလို့ compiler က option လို့ထင်ပြီး error ဖြစ်

// my error 3.Variable_And_Data_Types.java:68: error: class Student is public, should be declared in a file named Student.java
// public class Student{};  	=> public class နာမည်နဲ့ file name မတူလို့ error ဖြစ်

// my error 4.Caused by: java.lang.ClassNotFoundException: Variable_And_Data_Types.class
// 					=> .class မထည့်ရ