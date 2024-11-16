public class Task_4 {
    public static int findWord(String text, String word) {
        return text.indexOf(word);
    }
    public static int findWord(String text, String word, boolean ignoreCase) {
        if (ignoreCase) {
            return text.toLowerCase().indexOf(word.toLowerCase());
        } else {
            return text.indexOf(word);
        }
    }
    public static int findWord(String text, char character) {
        return text.indexOf(character);
    }

    public static void main(String[] args) {
        System.out.println(findWord("Java Programming", "Program"));
        System.out.println(findWord("Java Programming", "program", true));
        System.out.println(findWord("Hello", 'o'));
    }
}
