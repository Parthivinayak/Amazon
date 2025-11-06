package Practice;

public class Vehicle {
 public static void main(String[] args) {
	
		int  n = 10, firstnum= 0,secondnum=1;
		int nextnum;
		for(int i=1 ;i<=n;i++) {
			System.out.print(firstnum +",");
			nextnum = firstnum;
			firstnum=secondnum;
			secondnum=nextnum;
		}
		// TODO Auto-generated method stub

	}

}
