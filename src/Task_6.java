public class Task_6 {
    public static String buildText(String[] words) {
        return String.join(" ", words);
    }

    public static String buildText(String[] words, String separator) {
        return String.join(separator, words);
    }

    public static String buildText(String[] words, String separator, boolean capitalizeFirstLetter) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (capitalizeFirstLetter) {
                word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
            result.append(word);
            if (i < words.length - 1) {
                result.append(separator);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(buildText(new String[]{"Java", "is", "fun"}));
        System.out.println(buildText(new String[]{"Java", "is", "fun"}, "-"));
        System.out.println(buildText(new String[]{"java", "is", "fun"}, " ", true));
    }
}