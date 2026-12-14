package grinberga;

import java.awt.*;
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
    
    // KONSTRUKTORS - treniņcīņu logs
    public TrenincinasLogs(Pokemons pok1, Pokemons pok2) {
        this.pok1 = pok1;
        this.pok2 = pok2;

        setTitle("Pokémonu akadēmija - Treniņcīņa");
        setSize(1000, 700);
        setLocationRelativeTo(null); // KO NOZĪMĒ?
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // aizver tikai cīņas logu
        setLayout(new BorderLayout(10, 10));
        JPanel pokemonuPanelis = new JPanel(new GridLayout(1, 2));

        pokemonuPanelis.add(izveidotPokemonuPaneli(pok1, true)); // 1. pokemona informācija
        pokemonuPanelis.add(izveidotPokemonuPaneli(pok2, false)); // 2. pokemona informācija
        add(pokemonuPanelis, BorderLayout.CENTER);

        zurnals = new JTextArea(8, 40); // cīņas gājienu tekstuālai atspoguļošanai
        zurnals.setEditable(false);
        zurnals.setLineWrap(true);
        zurnals.setWrapStyleWord(true);
        
        zurnals.append("===== TRENIŅCĪŅA =====\n"); // sākotnējā informācija, ko atspoguļo teksta laukā
        zurnals.append(pok1.getNos() + " VS " + pok2.getNos() + "\n\n");

        pogas = new JPanel(new FlowLayout());
        JPanel apaksa = new JPanel(new BorderLayout()); // loga apakšdaļa ar darbību pogām
        apaksa.add(new JScrollPane(zurnals), BorderLayout.CENTER); //teksta lauku var ritināt
        apaksa.add(pogas, BorderLayout.SOUTH);
        add(apaksa, BorderLayout.SOUTH);

        izveidotPogas(); // katra pokemona tipa unikālās pogas
        atjaunotJoslas(); // sākotnējās HP un enerģijas vērtības
        setVisible(true);
    }

}
