package grinberga;

import java.util.*;
import javax.swing.*;

// PASKAIDROT EXTEND
public class TrenincinuPanelis extends JFrame {
	private final Pokemons pok1, pok2; // pok1 - trenera kontrolē, pok2 - datora kontrolē
    private final Random random = new Random();

    private JProgressBar hp1, hp2, en1, en2; // HP un enerģijas progresa joslas abiem pokemoniem
    private JTextArea zurnals;
    private JPanel pogas;
    
    private boolean beigusies = false; // nosaka, vai cīņa ir beigusies
    private boolean datoraKarta = false; // nosaka, vai ir datora gājiens

    // Pagaidu cīņas efekti, 0 elements - treneris, 1 - dators
    private final int[] paralize = new int[2]; // atlikušo paralizēto gājienu skaits
    private final int[] sasalums = new int[2]; // atlikušo sasaldēto gājienu skaits
    private final int[] degsana = new int[2]; // atlikušo degšanas gājienu skaits
    private final int[] degsanasSpeks = new int[2]; // HP daudzums, ko pokemons zaudē degšanas rezultātā
    private final boolean[] iegremdejies = new boolean[2]; // vai pokemons ir iegremdējies ūdenī

}
