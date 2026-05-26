package np;

public class Operators {

	public static void main(String[] args) {
		
		//1. Arithmetic Operator  -> (+, -, *, /)
		//2. Relational Operator  -> (==, !=, > , <, >=, <=,) return boolean;
		//3. Logical Operator     -> ( AND, OR, Not) (&&, ||, !) (& = bitwise AND 0,1 ပြောင်းပီး shift တာ) 
		//4. Assignment Operator  -> ( = )
		//5. Increment Operator   -> (++a prefix) (a++ postfix)
		
		
		//*** 1. Arithmetic Operator ***
		
		int a =7, b=3;
		
		int sum = a + b;
		int subtraction = a-b;
		int Multiply = a* b;
		int Division = a/b;					// inDivision -> int / 2 = int   //[ double /2 = double, float / 2 = float]
		int Modulus = a%b;
		int  power =(int) Math.pow(a, b);
		int PI =(int) Math.PI;
		
		System.out.println("*** 2. Arithmetic Operation ***");
		System.out.println("Addtion : "+ sum);
		System.out.println("Subtration : "+ subtraction);
		System.out.println("Multiplication : "+ Multiply);
		System.out.println("Division : "+ Division);
		System.out.println("Modulus : "+ Modulus);
		System.out.println("power : "+ power);
		System.out.println("PI : "+ PI);
		System.out.println("end==================================");
		System.out.println();
		
		
		//*** 2. Relational Operator ***  
		//  int a =7, b=3;
		System.out.println("*** 2. Relational Operation***");
		System.out.println("Equal to : "+ (a == b));
		System.out.println("Not Equal to : "+ (a != b));
		System.out.println("Greater Than : "+ (a > b));
		System.out.println("Less Than : "+ (a < b));
		System.out.println("Greatr Than or Equal "+ ( a >= b));
		System.out.println("Less Than or Equal : "+ (a <= b));
		System.out.println("end==================================");
		System.out.println();
		
		//*** 3. Logical Operator ***
		// int a =7, b=3;
		System.out.println("***3. Logical Operation ***");
		System.out.println("AND : " + ((a > b) && (a == b))); // false
		System.out.println("OR : "+ ((a > b) || (a == b)));   // true
		System.out.println("Not : "+( !(a == b)));			  // true
		System.out.println("end==================================");
		System.out.println();
		
		//***4. Assignment Operator ***
		System.out.println("**** 4. Assignment Operation ****");
		int x = 2*2;   // = is assignment Operator
		int y = a *b;
		System.out.println("= is assignment Operator");
		System.out.println("end==================================");
		System.out.println();
		
		// **** 5. Increment Operator ***
		int z = 10;
		System.out.println("**** 5. Increment Operation ****");
		System.out.println("++a => " + ++z );  //Increment first → use value
		System.out.println("a++ => "+ z++);    //Use value first → increment later
		
		
		
		
		

	}

}
