package Utils;
import java.util.Scanner;

public class Input {
    private static Scanner sc = new Scanner(System.in);

    public static int getInt(String text) {        
        System.out.print(text);
        int num = sc.nextInt();
        sc.nextLine();
        return num;
    }

    public static double getDouble(String text) {
        System.out.print(text);
        double num = sc.nextDouble();
        return num;
    }

    public static String getString(String text) {
        System.out.print(text);
        String str = sc.nextLine();
        return str;
    }

    public static char getChar(String text) {
        System.out.print(text);
        char ch = sc.nextLine().charAt(0);
        return ch;
    }

    public static int getInputMenu(String ... options) {
        int id = 1;
        int choice;
        System.out.println();
        for(String option: options) {
            System.out.println(id+" - "+option);
            id++;
        }
        id--;
        while(true) {
            System.out.println("0 - Exit");
            choice = getInt("Enter your choice between (0 - "+id+"): ");
            if(choice >= 0 && choice <= id) {
                return choice;
            } else {
                Output.showWarningOutput("Incorrect Input Try Again");
            }
        }
    }

    public static <T extends Enum<T>> int getEnumInput(T[] values) {
        int choice = 0;
        for(T t: values) {
            System.out.println(t.ordinal()+" - "+t.toString());
        }
        while(true) {
            System.out.println();
            choice = Input.getInt("Enter the index of the selection: ");
            if(choice >= 0 && choice < values.length) {
                return choice;
            } else {
                Output.showWarningOutput("Incorrect Input Try Again!");
            }
        }
    }

    public static boolean getEitherOrInput(String text) {
        System.out.print(text);
        String str = sc.nextLine();
        if(str.trim().isEmpty()) return true;
        return false;
    }
}
