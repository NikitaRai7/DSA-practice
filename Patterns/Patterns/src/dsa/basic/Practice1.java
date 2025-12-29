package dsa.basic;

public class Practice1 {
	public static void main(String[] arg) {
		int n = 4;
		int m = 5;
		pattern1(n);
		System.out.print("=========================\n");
		pattern2(n,m);
		System.out.print("=========================\n");
		pattern3(n);
		System.out.print("=========================\n");
		pattern4(n);
		System.out.print("=========================\n");
		pattern5(n);
		System.out.print("=========================\n");
		pattern6(n);
		System.out.print("=========================\n");
		pattern7(m);
		System.out.print("=========================\n");
		pattern8(m);
		System.out.print("=========================\n");
		pattern9(m);
			
		
	}
	public static void pattern9(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= i;j++) {
				if((i+j) % 2 == 0)
					System.out.print("1 ");
				else
					System.out.print("0 ");
			}
			System.out.println();
		}
	}
	public static void pattern8(int n) {
		int number = 1;
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= i;j++) {
				System.out.print(number +" ");
				number++;
			}
			System.out.println();
		}
	}
	public static void pattern7(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= n-i+1;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	public static void pattern6(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	public static void pattern5(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1; j <= i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void pattern4(int n) {
		for(int i =n; i >= 1; i--) {
			for(int j=1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void pattern3(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= n; j++) {
				if(i == j || j < i)
					System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void pattern2(int n,int m) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= m; j++) {
				if(i == 1 || i == n || j == 1 || j == m)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static void pattern1(int n) {
		for(int i =1; i <= n; i++) {
			for(int j=1; j <= n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
