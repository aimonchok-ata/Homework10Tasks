public class Task3 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("Hello beautiful world");

        // Index 6 is 'b', index 16 is 'w' (removes "beautiful ")
        sentence.delete(6, 16);

        System.out.println(sentence.toString());
    }
}