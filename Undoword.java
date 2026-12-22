import java.util.Scanner;

class Undoword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int i = s.length() - 1;

        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        while (i >= 0 && s.charAt(i) != ' ') {
            i--;
        }

        String result = s.substring(0, i + 1).trim();

        System.out.println(result);
    
    sc.close();
}}