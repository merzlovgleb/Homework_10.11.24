public class Task_3 {
        public static String replaceCharacter(String text, char oldChar, char newChar) {
            return text.replace(oldChar, newChar);
        }


        public static String replaceCharacter(String text, char oldChar, String newString) {
            return text.replace(String.valueOf(oldChar), newString);
        }


        public static String replaceCharacter(String text, String oldString, String newString) {
            return text.replace(oldString, newString);
        }

        public static void main(String[] args) {
            System.out.println(replaceCharacter("banana", 'a', 'o'));
            System.out.println(replaceCharacter("banana", 'a', "123"));
            System.out.println(replaceCharacter("banana", "na", "NA"));
        }
    }

