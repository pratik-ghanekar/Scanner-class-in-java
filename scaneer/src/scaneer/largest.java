package scaneer;
import java.util.Scanner;
public class largest {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the 1st ");
		int a =sc.nextInt();
		System.out.println("enter the 2nd ");
		int b=sc.nextInt();
		System.out.println("enter the 3rd ");
		int c=sc.nextInt();
		if(a>b&&a>c) {
			System.out.println("a is greater");
		}
		else if(b>c&&b>a){
				System.out.println("b is greater");
			}
		else {
				System.out.println("c is greater");
			}
		}
	}


