public class VowelCount {
    public static void main(String[] args) {
        String text = "Queue Is Awesome";
        String vowels = "aeiouAEIOU";
        int count = 0;
        // Count the vowels. Hint: a letter is a vowel if "aeiouAEIOU".indexOf(letter) >= 0
        for(i = 0; i < text.length(); i++ ) {
            String ch = text.substring(i, i + 1);
            if (vowels.indexOf(ch) >= 0) {
                count ++;
            }
        }
        System.out.println("There are " + count + " vowels in this text.");
    }
}
