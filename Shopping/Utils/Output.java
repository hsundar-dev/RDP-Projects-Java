package Utils;

public class Output {
    public static <T> void showOutput(T text) {
        System.out.println(text);
    }

    public static void showOutputF(String format, Object ... fields) {
        System.out.printf(format, fields);
    }

    public static void showSuccessOutput(String text) {
        System.out.println(Colors.GREEN+text+Colors.RESET);
    }
    
    public static void showWarningOutput(String text) {
        System.out.println(Colors.YELLOW+text+Colors.RESET);
    }

    public static void showInfoOutput(String text) {
        System.out.println(Colors.BLUE+text+Colors.RESET);
    }

    public static void showErrorOutput(String text) {
        System.out.println(Colors.RED+text+Colors.RESET);
    }
}
