import java.util.Arrays;

public class Task6 {

    public static void main(String[] args) {
        String[] Countries = {"USA", "Canada", "Mexico", "Brazil","Pakistan", "Argentina"};

        // Sort alphabetically
        Arrays.sort(Countries);

        // Last country
        String lastCountry = Countries[Countries.length - 1];

        // Position
        int position = Countries.length - 1;       // 0-based 
        int humanPosition = position + 1;          // 1-based

        // Print
        System.out.println("Last country alphabetically: " + lastCountry + ", Position: " + humanPosition);
    }
}