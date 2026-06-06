package codewars.practice.a1;

public class Kata {
    public static String addLetters(String... letters) {
        if (letters.length == 0) {
            return "z";
        }

        String[] alphabet =  {"a", "b", "c", "d", "e", "f",  "g", "h", "i", "j", "k", "l", "m",
                "n", "o", "p", "q",  "r", "s", "t", "u", "v", "w", "x", "y", "z"};

        int result = 0;
        for (String letter : letters) {
            for (int i = 0; i < alphabet.length; i++) {
                if (alphabet[i].equals(letter)) {
                    result += i + 1;
                }
            }
        }
        if (result > 26) {
            result = result % 26;
        }
        return alphabet[result - 1];
    }
}
