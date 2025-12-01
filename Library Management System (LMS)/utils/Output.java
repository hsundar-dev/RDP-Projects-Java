package utils;

public class Output {
	public static <T> void show(T text) {
		System.out.print(text);
	}

	public static void showN(String text) {
		System.out.println(text);
	}

	public static void showF(String format, Object ... fields) {
		System.out.printf(format, fields);
	}

	public static void showSuccessMessage(String text) {
		System.out.println(Colors.GREEN+text+Colors.RESET);
	}

	public static void showErrorMessage(String text) {
		System.out.println(Colors.RED+text+Colors.RESET);
	}

	public static void showInfoMessage(String text) {
		System.out.println(Colors.BLUE+text+Colors.RESET);
	}

	public static void showWarningMessage(String text) {
		System.out.println(Colors.YELLOW+text+Colors.RESET);
	}
}