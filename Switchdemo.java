package fundamentals;

public class Switchdemo {
  public static void main(String[] args) {
	int day = 10;
	switch(day) {
	case 1: {
		System.out.println("Monday");
		System.out.println("Java Class");
		break;
	}
	case 2: {
		System.out.println("Tuesday");
		System.out.println("Holiday");
		break;
	}
	case 3: {
		System.out.println("Wednesday");
		System.out.println("Temple");
		break;
	}
	case 4: {
		System.out.println("Thursday");
		System.out.println("Thunder Thursday");
		break;
	}
	case 5: {
		System.out.println("Friday");
		System.out.println("Applitude");
		break;
	}
	case 6: {
		System.out.println("Saturday");
		System.out.println("Fest");
		break;
	}
	case 7: {
		System.out.println("Sunday");
	    System.out. println("Lazy day");
		break;
	}
	default: {
		System.out.println("Invalid day");
	}
	}
 }
}
