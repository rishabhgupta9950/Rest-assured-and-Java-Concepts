package CodingPractice;

public class ReverseEachAndEveryWordInString {

	public static void main(String[] args) {
		String input = "My Name is Rishabh";
        String[] words = input.split(" ");

        String result = "";

        for (String word : words) {
            String rev = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                rev = rev + word.charAt(i);
            }
            result = result + rev + " ";
        }

        System.out.println(result.trim());

	}

}
