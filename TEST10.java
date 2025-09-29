package CHAPTER1;

public class TEST10 {

	public static void main(String[] args) {
		int []a= {10,20,30,40,50};
		System.out.println("even number");
		for(int num: a){
			if(num%2 ==0){
				System.out.println(num+" ");
				// TODO Auto-generated method stub
			}
		}
System.out.println("\nodd number");
for(int num : a) {
	if(num%2!=0) {
		System.out.println(num+" ");
	}
}
	}

}
