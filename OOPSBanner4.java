public class OOPSBanner4 {
    public static void main(String[] args) {
        // Construct each line using String.join()
        String[] banner = {
            String.join("", "OOOOOOO ", "OOOOOOO ", "PPPPPPP ", "SSSSSSS "),
            String.join("", "O     O ", "O     O ", "P     P ", "S       "),
            String.join("", "O     O ", "O     O ", "P     P ", "S       "),
            String.join("", "O     O ", "O     O ", "PPPPPPP ", "SSSSSSS "),
            String.join("", "O     O ", "O     O ", "P       ", "      S "),
            String.join("", "O     O ", "O     O ", "P       ", "      S "),
            String.join("", "OOOOOOO ", "OOOOOOO ", "P       ", "SSSSSSS ")
        };

        // Print each line using a for-each loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}