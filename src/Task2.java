public class Task2{
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("I love programming");

        // Index 7 is right before "programming"
        sentence.insert(7, "Java ");

        System.out.println(sentence.toString());
    }
}