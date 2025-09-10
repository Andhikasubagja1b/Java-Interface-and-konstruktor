package song;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class SongBeraksi {
    // --- Class SongBeraksi ---
    public static void main(String[] args) {
        for (int clap = 0; clap <= 5; clap++) {
            System.out.println("=== Verse " + (clap + 1) + " ===");
            new Song(clap); // panggil class Song, bukan BingoSong lagi
        }
    }
}

