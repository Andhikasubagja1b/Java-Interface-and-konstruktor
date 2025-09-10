/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package song;

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class Song {

   // --- Class Song --
    private int clapCount; // jumlah huruf yang diganti (clap)
    private final String word = "BINGO";

    // Konstruktor
    public Song(int clapCount) {
        this.clapCount = clapCount;
        printSong(); // otomatis nyanyi pas objek dibuat
    }

    // Method untuk cetak satu bait lagu
    private void printSong() {
        System.out.println("There was a farmer who had a dog,");
        System.out.println("And Bingo was his name-o.");

        // ulang 3x
        for (int i = 0; i < 3; i++) {
            System.out.println(buildClapWord());
        }

        System.out.println("And Bingo was his name-o.");
        System.out.println();
    }

    // Method untuk bikin kata sesuai jumlah clap
    private String buildClapWord() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            if (i < clapCount) {
                sb.append("(clap)");
            } else {
                sb.append(word.charAt(i));
            }

            if (i < word.length() - 1) {
                sb.append("-");
            }
        }
        return sb.toString();
    }
}

    
}
