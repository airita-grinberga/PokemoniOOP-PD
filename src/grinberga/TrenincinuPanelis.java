package grinberga;

import java.awt.*;
import java.util.*;
import javax.swing.*;

// TrenincinuPanelis manto JFrame, lai pie katras metodes ko izsauc uz šo logu (piem., setSize), nevajadzētu klāt rakstīt logs.setSize
public class TrenincinuPanelis extends JFrame {
	private static final long serialVersionUID = -3332928710231473890L;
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
    public TrenincinuPanelis(Pokemons pok1, Pokemons pok2) {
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

        JProgressBar hp = new JProgressBar(0, Math.max(1, p.getMaxHP())); // HP josla - vērtība atkarīga no tipa un līmeņa
        hp.setStringPainted(true); // attēlo joslas tekstu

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
            
            // pievieno notikuma apstrādātāju, kas izsauc attiecīgo metodi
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

    // ENERĢIJAS PATĒRIŅA APRĒĶINĀŠANA - spēcīgāki uzbrukumi patērē vairāk enerģijas
    private int energijasIzmaksas(Pokemons p, int darbiba) {
        if (darbiba == 3) return 0; // 4. darbība netērē enerģiju, bet atjauno pokemona resursus
        
        int paterins = Math.max(1, p.getEnergijasP()); // katra tipa individuālais enerģijas patēriņš

        switch (darbiba) {
            case 0: return paterins; // parastais uzbrukums
            case 1: return paterins * 2; // speciālā spēja
            case 2: return paterins * 3; // spēcīgais uzbrukums
            default: return 0;
        }
    }

    // PĀRBAUDE, VAI POKEMONS VAR VEIKT DARBĪBU
    private boolean varIzmantot(Pokemons p, int darbiba) {
        if (p.getEnergija() < energijasIzmaksas(p, darbiba)) // vai pietiek enerģija
            return false;

        // Elektriskajam pokemonam ir arī nepieciešams elektriskais lādiņš
        if (p instanceof ElektriskaisPokemons) {
            ElektriskaisPokemons el = (ElektriskaisPokemons) p;
            int[] ladinaIzmaksas = {10, 20, 30, 0}; // lādiņa patēriņš katrai darbībai
            return el.getElektribasLadins() >= ladinaIzmaksas[darbiba];
        }
        return true;
    }

    // TRENERA GĀJIENS
    private void speletajaGajiens(int darbiba) {
        if (beigusies == true || datoraKarta == true) return; // vai ir trenera kārta veikt gājienu

        if (!varIzmantot(pok1, darbiba)) { // vai pietiek enerģija
            JOptionPane.showMessageDialog(this, "Nepietiek enerģijas vai elektrības lādiņa!", 
            		"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.sp);
            return;
        }

        // pogas bloķētas kamēr ir pretinieka gājiens
        datoraKarta = true;
        mainitPogas(false);

        // Apstrādā degšanu, paralīzi un sasaldēšanu
        if (apstradatStatusu(pok1, 0)) {
            if (parbauditBeigas()) return; // vai pokemonam vēl ir HP
            izpilditDarbibu(pok1, pok2, darbiba, 1); // izpilda trenera izvēlēto darbību
        }

        atjaunotJoslas(); //atjauno HP un enerģijas joslas
        if (parbauditBeigas()) return; // vai cīņa nav beigusies

        // Pēc 1 sekundes dators veic gājienu - Timer neaptur Swing grafiskās saskarnes darbību
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> { // jānorāda, kurš timer ir jāieimportē, savādāk error
            if (!isDisplayable() || beigusies) return;
            datoraGajiens();
        });

        // Taimeris izpildās tikai 1 reizi
        timer.setRepeats(false);
        timer.start();
    }

    // DATORA GĀJIENA IZPILDE
    private void datoraGajiens() {
        if (beigusies == true) return;

        // Apstrādā datora pokemona statusa efektus
        if (apstradatStatusu(pok2, 1)) {
            if (parbauditBeigas()) return;

            ArrayList<Integer> pieejamas = new ArrayList<>(); // saraksts ar darbībām, kurām pietiek resursu
            for (int i=0; i<4; i++) // pārbauda visas četras darbības
                if (varIzmantot(pok2, i)) 
                    pieejamas.add(i);
                
            if (!pieejamas.isEmpty()) { // nejauši izvēlas vienu no pieejamajām darbībām 
                int darbiba = pieejamas.get(random.nextInt(pieejamas.size()));
                izpilditDarbibu(pok2, pok1, darbiba, 0); // datora pokemona darbība
            }
        }
        atjaunotJoslas();

        if (!parbauditBeigas()) { // ja cīņa turpinās, aktivizē trenera pogas
            datoraKarta = false;
            mainitPogas(true);
        }
    }

    // STATUSA EFEKTU APSTRĀDE - atgriež true, ja pokemons drīkst veikt gājienu
    private boolean apstradatStatusu(Pokemons p, int indekss) {

        // DEGŠANA - pokemons zaudē HP
        if (degsana[indekss] > 0) {
            p.setHP(p.getHP() - degsanasSpeks[indekss]);
            zurnals.append(p.getNos() + " deg un zaudē " + degsanasSpeks[indekss] + " HP!\n");
            degsana[indekss]--; // samazina atlikušo degšanas gājienu skaitu 
        }
        atjaunotJoslas();

        if (p.getHP() <= 0) return false; // ja HP <= 0, pokemons ir zaudējis

        // SASALDĒŠANA - pokemons izlaiž gājienu
        if (sasalums[indekss] > 0) {
            sasalums[indekss]--;
            zurnals.append(p.getNos() + " ir sasaldēts un izlaiž gājienu!\n");
            return false;
        }

        // PARALIZĒŠANA - pokemons izlaiž gājienu
        if (paralize[indekss] > 0) {
            paralize[indekss]--;
            zurnals.append(p.getNos() + " ir paralizēts un izlaiž gājienu!\n");
            return false;
        }
        return true; // pokemons var veikt darbību, nav bloķēts
    }
    
    // POKEMONA IZVĒLĒTĀS DARBĪBAS IZPILDE
    // uzbrucejs - pokemons, kurš veic darbību
    // merkis - pokemons, pret kuru tiek veikta darbība
    // darbiba - izvēlētās darbības indekss
    // merkaIndekss - mērķa pozīcija statusa efektu masīvos
    private void izpilditDarbibu(Pokemons uzbrucejs, Pokemons merkis, int darbiba, int merkaIndekss) {
        String[] nosaukumi = iegutDarbibas(uzbrucejs); //iegūst tipam atbilstošās darbības
        zurnals.append(uzbrucejs.getNos() + " izmantoja " + nosaukumi[darbiba] + "!\n");
        uzbrucejs.setEnergija(uzbrucejs.getEnergija() -energijasIzmaksas(uzbrucejs, darbiba)); // atņem nepieciešamo enerģiju
        
        int bojajums = 0; // sākotnējais bojājums

        // ELEKTRISKAIS
        if (uzbrucejs instanceof ElektriskaisPokemons) {
            ElektriskaisPokemons p = (ElektriskaisPokemons) uzbrucejs;

            switch (darbiba) {
                case 0: // ZIBENS TRIECIENS - bojājums atkarīgs no zibens spēka
                	bojajums = p.getZibensSpeks();
                    p.setElektribasLadins(p.getElektribasLadins() - 10); // -10 elektriskais lādiņš
                    break;
                case 1: // PARALIZĒJOŠAIS UZBRUKUMS
                    bojajums = Math.max(1, p.getZibensSpeks() / 2); // puse no zibens bojājumiem
                    p.setElektribasLadins(p.getElektribasLadins() - 20); // -20 elektriskais lādiņš

                    if (random.nextDouble() < p.getParalizesanasIespeja()) { // vai izdevās nejauša paralizēšana
                        paralize[merkaIndekss] = 1; // pretinieks izlaiž 1 gājienu
                        zurnals.append(merkis.getNos() + " tika paralizēts!\n");
                    }
                    break;
                case 2: // PĀRSLODZES UZBRUKUMS

                    // Pārslodzes līmenis palielina bojājumus
                    bojajums = p.getZibensSpeks() + p.getParslodzesLimenis(); // palielina bojājumus
                    p.setElektribasLadins(p.getElektribasLadins() - 30); // -30 elektriskais lādiņš
                    int pasam = Math.max(1, p.getParslodzesLimenis() / 4); // pārslodze nodar bojājumu arī uzbrucējam
                    uzbrucejs.setHP(uzbrucejs.getHP() - pasam);
                    zurnals.append(uzbrucejs.getNos() +" pārslodzes dēļ zaudēja " + pasam + " HP!\n");
                    break;
                case 3: // UZLĀDĒŠANĀS
                    p.setElektribasLadins(p.getElektribasLadins() + 25); // +25 elektriskais lādiņš
                    atjaunotEnergiju(p, 15); // +15 enerģija
                    break;
            }
        }

        // LEDUS
        else if (uzbrucejs instanceof LedusPokemons) {
            LedusPokemons p = (LedusPokemons) uzbrucejs;
            switch (darbiba) {
                case 0: // LEDUS TRIECIENS - bojājums atkarīgs no ledus spēka
                    bojajums = p.getLedusSpeks();
                    break;
                case 1: // SASALDĒŠANAS UZBRUKUMS
                    bojajums = Math.max(1, p.getLedusSpeks() / 2); // puse no ledus bojājumiem
                    double iespeja = Math.min(0.75, p.getSasaldesanasIespeja() + p.getAukstumaLimenis() * 0.001); // aukstuma līmenis palielina sasaldēšanas iespēju, max - 75%
                    if (random.nextDouble() < iespeja) { // vai pretinieks tiek sasaldēts
                        sasalums[merkaIndekss] = 1; // pretinieks izlaiž 1 gājienu
                        zurnals.append(merkis.getNos() + " tika sasaldēts!\n");
                    }
                    break;
                case 2: // LEDUS VĒTRA
                    bojajums = p.getLedusSpeks() + p.getAukstumaLimenis() / 2; // aukstuma līmenis palielina uzbrukuma bojājumu
                    break;
                
                case 3: // ATPŪTA
                    atjaunotEnergiju(p, 25); // +25 enerģija
                    break;
            }
        }

        // ŪDENS
        else if (uzbrucejs instanceof UdensPokemons) {
            UdensPokemons p = (UdensPokemons) uzbrucejs;
            switch (darbiba) {
                case 0: // ŪDENS TRIECIENS - bojājums atkarīgs no ūdens spēka
                    bojajums = p.getUdensSpeks();
                    break;
                case 1: // DZIEDĒŠANĀS
                    int pirms = p.getHP();                   
                    p.setHP(p.getHP() + p.getDziedesanasSpeks()); // atjauno HP atbilstoši dziedēšanas spēkam
                    zurnals.append(p.getNos() + " atjaunoja " + (p.getHP() - pirms) + " HP!\n");
                    break;
                case 2: // IEGREMDĒŠANĀS
                    int savsIndekss = merkaIndekss == 0 ? 1 : 0; // pokemona indekss
                    iegremdejies[savsIndekss] = true; // aktivizē iespēju izvairīties no nākamā uzbrukuma
                    zurnals.append(p.getNos() + " iegremdējās ūdenī!\n");
                    break;
                case 3: // ATPŪTA
                    atjaunotEnergiju(p, 25); // +25 enerģija
                    break;
            }
        }

        // UGUNS
        else if (uzbrucejs instanceof UgunsPokemons) {
            UgunsPokemons p = (UgunsPokemons) uzbrucejs;
            switch (darbiba) {
                case 0: // UGUNS TRIECIENS - bojājums atkarīgs no uguns spēka
                    bojajums = p.getUgunsSpeks();
                    break;
                case 1: // DEDZINOŠAIS UZBRUKUMS
                    bojajums = Math.max(1, p.getUgunsSpeks() / 2); // puse no uguns spēka bojājuma
                    if (random.nextDouble() < p.getDedzinasanasIespeja()) { // pārbauda aizdedzināšanas iespēju
                        degsana[merkaIndekss] = 3; // pretinieks deg 3 gājienus
                        degsanasSpeks[merkaIndekss] = Math.max(1, p.getKarstumaLimenis() / 5); // karstuma līmenis nosaka degšanas bojājumu
                        zurnals.append(merkis.getNos() + " aizdegās!\n");
                    }
                    break;        
                case 2: // LIESMU EKSPLOZIJA
                    bojajums = p.getUgunsSpeks() + p.getLiesmuIntensitate(); // liesmu intensitāte palielina uzbrukuma spēku
                    break;
                case 3: // ATPŪTA
                    atjaunotEnergiju(p, 25); // +25 enerģija
                    break;
            }
        }

        if (bojajums > 0)  // ja tika nodarīts bojājums, aprēķina faktisko HP zudumu
            nodaritBojajumu(merkis, bojajums, merkaIndekss);
        zurnals.append("\n");
    }

    // BOJĀJUMU APRĒĶINĀŠANA - ņem vērā iegremdēšanos un aizsardzību
    private void nodaritBojajumu(Pokemons merkis, int bojajums, int indekss) {

        // vai ir iegremdējies
        if (iegremdejies[indekss]) {
            iegremdejies[indekss] = false; // iegremdēties var tikai uz vienu uzbrukumu

            if (merkis instanceof UdensPokemons) {
                UdensPokemons p = (UdensPokemons) merkis;
                int iespeja = Math.min(75, p.getIegremdesanasLimenis()); //iegremdēšanās līmenis nosaka izveirīšanās iespēju, max - 75%
                if (random.nextInt(100) < iespeja) { // nejauša izdevusies izvairīšanās
                    zurnals.append(merkis.getNos() + " izvairījās no uzbrukuma!\n");
                    return; // ja izdodas, netiek nodarīti bojājumi
                }
            }
        }
        
        // aizsardzības aprēķins
        int aizsardziba = 0;
        if (merkis instanceof LedusPokemons) {
            aizsardziba = ((LedusPokemons) merkis).getAizsardziba();
            
        if (merkis instanceof UdensPokemons) 
            aizsardziba = ((UdensPokemons) merkis).getAizsardziba();
        

        int faktiskaisBojajums = Math.max(1, bojajums - aizsardziba / 4); // aizsardzība samazina bojājumus, min bojājums - 1 HP
        int pirms = merkis.getHP(); // HP pirms uzbrukuma
        merkis.setHP(merkis.getHP() - faktiskaisBojajums); // samazina pretinieka HP
        int zaudets = pirms - merkis.getHP(); // faktiski zaudētais HP daudzums
        zurnals.append(merkis.getNos() + " zaudēja " + zaudets + " HP!\n");
        }// rezultāts cīņas teksta laukā
    }

    // ENERĢIJAS ATJAUNOŠANA - nevar pārsniegt aprēķināto max enerģiju
    private void atjaunotEnergiju(Pokemons p, int daudzums) {
        int maksimums = p.getSakEnergija() + p.getLimenis() * 2; // max enerģija
        p.setEnergija(Math.min(maksimums, p.getEnergija() + daudzums)); // atjauno enerģiju, nepārsniedzot max
    }

    // HP UN ENERĢIJAS JOSLU ATJAUNOŠANA
    private void atjaunotJoslas() {
        // Atjauno HP joslu vērtības
        hp1.setValue(pok1.getHP());
        hp2.setValue(pok2.getHP());

        // Atjauno enerģijas joslu vērtības
        en1.setValue(pok1.getEnergija());
        en2.setValue(pok2.getEnergija());

        // Parāda pašreizējo un maksimālo HP
        hp1.setString("HP: " + pok1.getHP() + "/" + pok1.getMaxHP());
        hp2.setString("HP: " + pok2.getHP() + "/" + pok2.getMaxHP());

        // Parāda pašreizējo enerģiju
        en1.setString("Enerģija: " + pok1.getEnergija());
        en2.setString("Enerģija: " + pok2.getEnergija());

        zurnals.setCaretPosition(zurnals.getDocument().getLength()); // Automātiski ritina teksta lauku līdz jaunākajam ierakstam
    }

    // DARBĪBU POGU AKTIVIZĒŠANA VAI BLOĶĒŠANA
    private void mainitPogas(boolean aktivs) {
        for (Component c : pogas.getComponents()) // maina visu pogu pieejamību
            c.setEnabled(aktivs);
    }

    // CĪŅAS BEIGU PĀRBAUDE
    private boolean parbauditBeigas() {
        if (pok1.getHP() <= 0 && pok2.getHP() <= 0) { // vai abi pokemoni ir zaudējuši visus HP
            beigtCinu("Neizšķirts!");
            return true;
        } else if (pok1.getHP() <= 0) {// vai trenera pokemons ir zaudējis
            beigtCinu(pok2.getNos() + " uzvarēja!");
            return true;
        } else if (pok2.getHP() <= 0) { // vai datora pokemons ir zaudējis
            beigtCinu(pok1.getNos() + " uzvarēja!");
            return true;
        }
        return false; // cīņa turpinās
    }

    // CĪŅAS PABEIGŠANA
    private void beigtCinu(String rezultats) {
        if (beigusies == true) return;
        beigusies = true;
        mainitPogas(false);
        zurnals.append("\n===== CĪŅA BEIGUSIES =====\n"); // cīņas rezultāts teksta laukā
        zurnals.append(rezultats + "\n");
        // KAUT KĀDS GIF
        JOptionPane.showMessageDialog(this, rezultats, "Pokemonu akadēmjia - rezultāts", JOptionPane.INFORMATION_MESSAGE);
    }
}