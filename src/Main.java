public class Main {
    public static String formatText(String text) {
        return text.toUpperCase();
    }
    public static String formatText(String text, boolean toUpperCase) {
        return toUpperCase ? text.toUpperCase() : text.toLowerCase();
    }


    public static String formatText(String text, int start, int end) {
        return text.substring(start, end).toUpperCase();
    }

    public static void main(String[] args) {
        System.out.println(formatText("hello"));
        System.out.println(formatText("HELLO", false));
        System.out.println(formatText("java programming", 0, 4));
    }
}