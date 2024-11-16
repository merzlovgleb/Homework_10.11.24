public class Task_5 {
        public static String trimAndConvertCase(String text) {
            return text.trim().toUpperCase();
        }
        public static String trimAndConvertCase(String text, boolean toUpperCase) {
            text = text.trim();
            if (toUpperCase) {
                return text.toUpperCase();
            } else {
                return text.toLowerCase();
            }
        }
        public static String trimAndConvertCase(String text, boolean toUpperCase, boolean removeAllSpaces) {
            text = text.trim();
            if (removeAllSpaces) {
                text = text.replace(" ", "");
            }
            if (toUpperCase) {
                return text.toUpperCase();
            } else {
                return text.toLowerCase();
            }
        }

        public static void main(String[] args) {
            System.out.println(trimAndConvertCase(" Java "));
            System.out.println(trimAndConvertCase(" Java ", false));
            System.out.println(trimAndConvertCase(" Java Programming ", true, true));
        }
    }