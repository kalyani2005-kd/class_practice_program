package CHAPTER1;

public class Animal {
   void sound() {
	   System.out.println("animal makes sound");
   }
  }

class Dog extend Animal {
	void sound()
	{
		System.out.println("dog barks");
	}
}
class Cat  extends Animal{
	void sound()
	{
		System.out.println("cat meow");
	}
} 
class Cow extends Animal{
	void sound() {
		System.out.println("cow moos");
		
	}
}

public class Geeks{
	public static void main(String[] args) {
		Animal a;
		a = new Dog();
		a.sound();
		a = new Cat();
		a.sound();
		
	}
}