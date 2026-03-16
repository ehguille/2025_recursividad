package recursividad;

public class Recursividad {
	
	public Recursividad() {
		System.out.println(fibonacci(10));
		System.out.println(factorial(5));
	}
	
	
	public int fibonacci(int n) {
		System.out.println("Calculando fibonacci de n="+n);
		if(n==0||n==1) {
			System.out.println("n="+n+", devolviendo "+n);
			return n;
		}
		else {
			System.out.println("n!=0 y n!=1, calculando fibonacci de "+(Integer)(n-1)+" y "+(Integer)(n-2));
			return fibonacci(n-1) + fibonacci(n-2);
		}
		
	}
	
	public  int factorial(int n) {
		System.out.println("Calculando el factorial de "+n);
		if(n==1) {
			System.out.println("n es igual a 1, así que devuelvo 1");
			return 1;
		}
		else {
			System.out.println("n es igual a "+(Integer)n+", calculo el factorial de "+(Integer)(n-1));
			return n*factorial(n-1);
		}
	}
	

	public static void main(String[] args) {
		new Recursividad();

	}

}