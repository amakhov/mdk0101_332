package lesson_interface.translate;

public class App {
    public static void main(String[] args) {
        EnglishTranslator englishTranslator = new EnglishTranslator();
        SpanishTranslator spanishTranslator = new SpanishTranslator();
        System.out.println(englishTranslator.translate());
        System.out.println(spanishTranslator.translate());
    }
}
