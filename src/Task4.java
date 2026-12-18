public class Task4 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("I like Pythin");

        // Index 11 is 'i' in "Pythin"
        sentence.setCharAt(11, 'o');

        System.out.println(sentence.toString());
    }
}
