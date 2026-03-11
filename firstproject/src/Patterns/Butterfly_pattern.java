package Patterns;

public class Butterfly_pattern {

	public static void main(String[] args) {
		int stars = 0;
		int space = 8;

		for (int i = 1; i <= 8; i++) {
//			left stars
			for (int x = 0; x < stars; x++) {
				System.out.print("*");
			}
//			System.out.println();

//		space
			for (int y = 1; y <= space; y++) {
				System.out.print(" ");
			}

//	right stars
			for (int z = 1; z <= stars; z++) {
				System.out.print("*");
			}

			System.out.println();

			if (i < 5) {
				stars++;
				space -= 2;
			} else {
				stars--;
				space += 2;
			}
		}
	}
}
