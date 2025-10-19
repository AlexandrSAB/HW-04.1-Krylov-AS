/*
1. Создать массив с набором слов (10-20 слов, должны встречаться повторяющиеся). Найти и вывести список уникальных
слов, из которых состоит массив. Посчитать, сколько раз встречается каждое слово
        */

public class Main {
    public static void main(String[] args) {
        String[] wordArray = {"один", "три", "восемь", "двадцать", "пятнадцать", "сорок", "восемь",
                "девять", "один", "шесть", "три", "двадцать", "восемь", "двадцать", "восемнадцать", "два", "четыре"};
        WordCount[] words = new WordCount[wordArray.length];
        int wordCountFilled = 0;

        for (int i = 0; i < wordArray.length; i++) {
            boolean existInWords = false;
            for (int j = 0; j < wordCountFilled; j++) {
                if (words[j].word.equals(wordArray[i])) {
                    words[j].count++;
                    existInWords = true;
                }
            }
            if (existInWords == false) {
                WordCount newWord = new WordCount(wordArray[i], 1);
                words[wordCountFilled] = newWord;
                wordCountFilled++;
                }
            }

        for (int j = 0; j < wordCountFilled; j++) {
            words[j].PrintWordCount();
        }
    }
    }


