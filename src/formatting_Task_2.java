public class formatting_Task_2 {
    public static void analyzeText(String text) {
        // Подсчет количества слов
        int wordsCount = countWords(text);

        // Подсчет количества предложений
        int sentenceCount = countSentence(text);

        // Вывод первых трёх слов
        printFirstThreeWords(text);
    }

    public static String[] splitTextByWords(String text) {
        return text.split("");
    }

    public static int countWords(String text) {
        String[] words = splitTextByWords(text);
        int wordCount = words.length;
        System.out.println("Количество слов: " + wordCount);
        return wordCount;
    }

    public static int countSentence(String text) {
        String[] sentences = text.split("[.!?]");
        int sentenceCount = sentences.length;
        System.out.println("Количество предложений: " + sentenceCount);
        return sentenceCount;
    }

    public static void printFirstThreeWords(String text) {
        String[] words = splitTextByWords(text);
        for (int i = 0; i < Math.min(3, words.length); i++) {
            System.out.println("Слово " + (i + 1) + ": " + words[i]);
        }
    }
}

