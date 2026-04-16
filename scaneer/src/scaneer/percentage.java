package scaneer;
import java.util.Scanner;
public class percentage {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the 5 subject marks");
		float a=sc.nextInt();
		float b= sc.nextInt();
		float c=sc.nextInt();
		float d= sc.nextInt();
		float e=sc.nextInt();
		float z=a+b+c+d+e;
		float y=a+b+c+d+e/5;
		System.out.println(z+" is the total\n"+y+" is the average ");
	}

}
