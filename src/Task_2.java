
public class Task_2 {
    public static boolean containsSubstring(String text, String substring) {
        return text.contains(substring);
    }

    // Перегрузка 1: проверка наличия подстроки с опцией игнорирования регистра
    public static boolean containsSubstring(String text, String substring, boolean ignoreCase) {
        if (ignoreCase) {
            return text.toLowerCase().contains(substring.toLowerCase());
        } else {
            return text.contains(substring);
        }
    }

    // Перегрузка 2: проверка наличия символа в строке
    public static boolean containsSubstring(String text, char character) {
        return text.indexOf(character) != -1;
    }

    public static void main(String[] args) {
        System.out.println(containsSubstring("Java Programming", "prog"));
        System.out.println(containsSubstring("Java Programming", "Prog", true));
        System.out.println(containsSubstring("Hello", 'e'));
    }
}