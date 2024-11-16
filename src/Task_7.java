public class Task_7 {
    public static String removeNonAlphanumeric(String text) {
        return text.replaceAll("[^a-zA-Z0-9]", "");

    }
    public static String removeNonAlphanumeric(String text, boolean toUpperCase) {
        String cleanedText = text.replaceAll("[^a-zA-Z0-9]", "");
        return toUpperCase ? cleanedText.toUpperCase() : cleanedText;
    }
    public static String removeNonAlphanumeric(String text, String allowedSymbols) {
        // Создаем регулярное выражение, которое позволяет буквы, цифры и символы из allowedSymbols
        String regex = "[^a-zA-Z0-9" + escapeSpecialChars(allowedSymbols) + "]";
        return text.replaceAll(regex, "");
    }
    private static String escapeSpecialChars(String allowedSymbols) {
        StringBuilder escaped = new StringBuilder();
        for (char c : allowedSymbols.toCharArray()) {
            if ("[](){}.*+?$^|#\\".indexOf(c) != -1) {
                escaped.append("\\");
            }
            escaped.append(c);
        }
        return escaped.toString();
    }
    public static void main(String[] args) {
        System.out.println(removeNonAlphanumeric("Hello, World!123"));
        System.out.println(removeNonAlphanumeric("Hello, World!123", true));
        System.out.println(removeNonAlphanumeric("Hello, World!123", "!"));
    }
}