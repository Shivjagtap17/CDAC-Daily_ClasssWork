
public class TestDemo {
	static void UpdateVal(int x, int y) {
		x++;
		y++;
	}
	
	public static void main(String[] args) {
		int a =100, b =200;
		UpdateVal(a,b);
		System.out.println("a and b value before calling "+"a="+a+" b= "+b);
		UpdateVal(ref a,ref b);
		System.out.println("a and b value before calling "+"a="+a+" b= "+b);
		
	}


}
