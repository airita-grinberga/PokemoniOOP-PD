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
    

    // POKEMONA INFORMĀCIJAS PANELIS - nosaukums, līmenis, GIF, HP, enerģija
    private JPanel izveidotPokemonuPaneli(Pokemons p, boolean pirmais) {
        JPanel panelis = new JPanel(new BorderLayout(5, 5));
        JLabel nosaukums = new JLabel(p.getNos() + " | Līmenis: " + p.getLimenis(), SwingConstants.CENTER); // nosaukums, līmenis
        JLabel gif = new JLabel(p.b); // GIF
        gif.setHorizontalAlignment(SwingConstants.CENTER);

        JProgressBar hp = new JProgressBar(0, Math.max(1, p.getMaxHp())); // HP josla - vērtība atkarīga no tipa un līmeņa
        hp.setStringPainted(true); // KO NOZĪMĒ?

        JProgressBar en = new JProgressBar(0, Math.max(1, p.getSakEnergija() + p.getLimenis() * 2)); // Enerģijas josla - max vērt. atkarīga mo sākuma enerģijas un pokemona līmeņa
        en.setStringPainted(true);

        JPanel joslas = new JPanel(new GridLayout(2, 1)); // joslas viena zem otras
        joslas.add(hp);
        joslas.add(en);

        // Informācijas izvietošana panelī
        panelis.add(nosaukums, BorderLayout.NORTH);
        panelis.add(gif, BorderLayout.CENTER);
        panelis.add(joslas, BorderLayout.SOUTH);

        // Lai cīņas laikā varētu mainīt joslu vērtības, saglabā atsauces uz atb. joslām
        if (pirmais == true) {
            hp1 = hp;
            en1 = en;
        } else {
            hp2 = hp;
            en2 = en;
        }

        return panelis;
    }


    // PIEEJAMO DARBĪBU NOTEIKŠANA - katram pokemona tipam savas
    private String[] iegutDarbibas(Pokemons p) {
        if (p instanceof ElektriskaisPokemons) 
            return new String[]{"Zibens trieciens", "Paralizēt", "Pārslodze", "Uzlādēties"};

        if (p instanceof LedusPokemons) 
            return new String[]{"Ledus trieciens", "Sasaldēt", "Ledus vētra", "Atpūsties"};

        if (p instanceof UdensPokemons) 
            return new String[]{"Ūdens trieciens", "Dziedēties", "Iegremdēties", "Atpūsties"};
        
        return new String[]{"Uguns trieciens","Aizdedzināt","Liesmu eksplozija", "Atpūsties"};
    }


    // DARBĪBU POGU IZVEIDOŠANA
    private void izveidotPogas() {
        pogas.removeAll(); // izdzēš iepriekšējās pogas
        String[] darbibas = iegutDarbibas(pok1); // iegūst trenera pokemona darbības

        for (int i = 0; i < darbibas.length; i++) {
            final int izv = i;
            JButton poga = new JButton(darbibas[i]);
            // KO NOZĪMĒ?
            poga.addActionListener(e -> speletajaGajiens(izv)); // nospiežot pogu, tiek izpildīts trenera gājiena
            pogas.add(poga);
        }

        JButton padoties = new JButton("Padoties"); // iespēja padoties
        padoties.addActionListener(e -> {
            if (beigusies || datoraKarta) return; // nevar padoties, ja cīņa ir beigusies vai ir datora gājiens
            int atbilde = JOptionPane.showConfirmDialog(this, "Vai tiešām vēlies padoties?", 
            		"Pokemonu akadēmija - treniņcīņa", JOptionPane.YES_NO_OPTION);

            if (atbilde == JOptionPane.YES_OPTION) // apstiprinājuma gadījumā, uzvar dators
            	beigtCinu(pok2.getNos() + " uzvarēja!");  
        });
        pogas.add(padoties);
        // Atjauno pogu paneļa izkārtojumu un izskatu
        pogas.revalidate();
        pogas.repaint();
    }


}
