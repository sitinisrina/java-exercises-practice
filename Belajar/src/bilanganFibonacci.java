
public class bilanganFibonacci {
	

//	public static void main(String[] args) {
//		int a = 0;
//		int b = 1;
//		for (int i =0; i <= 10; i++) {
//			System.out.print(a + " ");
//			a = a + b;
//			b = a - b;
//		}
//	}
	
	public static int[] fibonacciFor1(int count) {
		int a = 1;
		int b = 1;
		int[] result = new int[count];
		for (int i = 0; i < count; i++) {
			result[i] = a;
			int next = a + b;
			a = b;
			b = next;
		}
		return result;
	}
	
	public static int fibRekursif (int count) {
		if (count <= 1) {
			return 1;
		}
		int n1 = fibRekursif(count - 2);
		int n2 = fibRekursif(count - 1);
		int temporary = n1 + n2;
		return temporary;
	}
	
	public static void fibonacciWhile2(int maxFib) {
		int a = 0;
		int b = 1;
		while (a < maxFib ) {
			System.out.print(a + " ");
			a = a + b;
			b = a - b;
			maxFib++;
		}
	}

	
	public static int[] fibonacciWhile(int count) {
		int a = 0;
		int b = 1;
		int[] result = new int[count];
		int i = 0;
		while (i < count) {
			result[i] = a;                    
			a = a + b;
			b = a - b;
			i++;
		}
		return result;
	}
	
	public static int[] fibonacciDoWhile(int count) {
		int a = 0;
		int b = 1;
		int[] result = new int[count];
		int i = 0;
		do {
			result[i] = a;
			a = a + b;
			b = a - b;
			i++;
		} while (i < count);
		return result;
	}
	
	public static void main(String[] args) {
		int number = 20;
//		int fib = fibRekursif(number);
//		System.out.println(fib);
	
		int[] fact = fibonacciFor1(number);
		for (int i = 0; i < fact.length; i++) {
			System.out.print(fact[i] + " ");
	    }
//		for (int i : fact) {
//			System.out.print(i + " ");
//		}
//		int i =0;
//		while (i < fact.length) {
//			System.out.print(fact[i] + " ");
//			i++;
//		}
//		int i = 0;
//		do {
//			System.out.print(fact[i] + " ");
//			i++;
//		} while (i < fact.length);
	}

}
