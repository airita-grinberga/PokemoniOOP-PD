# Objektorientēta Java programma "Pokemonu akadēmija"

Programmas mērķis ir demonstrēt objektorientētas programmēšanas pamatpricipus mantošana (inheritance), iekapsulēšana (encapsulation), abstrakcija (abstraction) un polimorfisms (polymorphism) Pokemonu tematikā.
Programma izstrādāta izmantojot JOptionPane dialoglodziņus.

## Programmas funkcionalitāte

### Direktora iespējas

- Reģistrēt trenerus;
- Pievienot Pokemonus konkrētam trenerim;
- Apskatīt treneru un Pokemonu informāciju;
- Dzēst trenerus vai Pokemonus.

### Trenera iespējas

- Pieslēgties ar lietotājvārdu un paroli;
- Apskatīt sev piešķirtos Pokemonus un to raksturlielumus;
- Trenēt Pokemonus, attīstot to īpašības un iegūstot pieredzi (XP);
- Dziedēt Pokemonus (+HP);
- Attīstīt Pokemonus, sasniedzot atbilstošu līmeni;
- Rīkot treniņcīņas starp 2 saviem Pokemoniem.

## Pokemonu tipi

Programmā ir četri Pokemonu tipi, katrs ar saviem unikālajiem atribūtiem un atšķirīgām cīnīšanās iespējām.

| Tips | Unikālie atribūti | Nozīme cīņā |
| --- | --- | --- |
| Elektriskais | Zibens spēks, paralizēšanas iespēja, pārslodzes līmenis, elektrības lādiņš | Uzbrukuma bojājumi, pretinieka paralizēšana, spēcīgs uzbrukums ar pašbojājuma risku un lādiņa patēriņš. |
| Ledus | Ledus spēks, sasaldēšanas iespēja, aukstuma līmenis, aizsardzība | Ledus uzbrukumi, sasaldēšana, aukstuma efekti un saņemto bojājumu samazināšana. |
| Ūdens | Ūdens spēks, dziedēšanas spēks, iegremdēšanas līmenis, aizsardzība | Uzbrukumi, HP atjaunošana, izvairīšanās no uzbrukuma un aizsardzība. |
| Uguns | Uguns spēks, dedzināšanas iespēja, karstuma līmenis, liesmu intensitāte | Uguns uzbrukumi, degšanas efekts, tā radītie bojājumi un spēcīgāki liesmu uzbrukumi. |

Visiem Pokemoniem ir arī kopīgie raksturlielumi, piemēram, **līmenis, pieredzes punkti (XP), veselības punkti (HP) un enerģija**. 
## Treniņcīņas

Treneris izvēlas **2 Pokemonus**:

1. Vienu Pokemonu kontrolē treneris, izvēloties tā darbības.
2. Otru Pokemonu vada dators, izvēloties darbības pēc nejaušības principa.
3. Uzbrukumi patērē resursus un var radīt bojājumus vai īpašus statusa efektus.
4. Cīņas gaitā tiek atjaunināti HP un citi rādītāji.
5. Cīņas žurnālā tiek parādīta informācija par veiktajām darbībām.
6. Cīņa beidzas, kad izpildās beigu nosacījumi.

## Datu saglabāšana

Treneru saraksts un ar tiem saistītie Pokemonu objekti tiek saglabāti failā, izmantojot **Java objektu serializāciju**. Programma var nolasīt iepriekš saglabātos datus, lai tie nepazustu pēc programmas aizvēršanas.

## Programmas lokālas versijas iegūšana (no Git Bash termināļa)
```
git clone https://github.com/airita-grinberga/GTA-formativais.git
```
