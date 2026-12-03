import java.util.*;


public class DataStructuresDolgozat {

    public static void main(String[] args) {

        // Hozz létre egy változót, mely fővárosok neveit tárolja.
        // 1 pont
        List<String> fovarosok = new ArrayList<>();

        // Tartalmazza az alábbi adatokat: "Wien", "Budapest", "Prag", "Bratislava"
        // 2 pont
        fovarosok.add("Wien");
        fovarosok.add("Budapest");
        fovarosok.add("Prag");
        fovarosok.add("Bratislava");

        // Írasd ki a fővárosokat!
        // 1 pont
        System.out.println(fovarosok);

        // Add hozzá a "Ljubljana", "Sarajevo" és "Zagreb" értékeket a fővásrosok listájához
        // az ujElemHozzaadasa() metódussal
        // 3 pont
        ujElemHozzaadasa(fovarosok, "Ljubljana");
        ujElemHozzaadasa(fovarosok, "Sarajevo");
        ujElemHozzaadasa(fovarosok, "Zagreb");

        // Írasd ki a fővárosokat!
        // 1 pont
        System.out.println(fovarosok);

        // Töröld a fővárosok listából "Sarajevo" elemet a torolElemet() metódussal
        // 1 pont
        torolElemet(fovarosok, "Sarajevo");

        // Írasd ki a fővárosokat!
        // 1 pont
        System.out.println(fovarosok);

        // Hozz létre egy változót, mely főváros, ország párokat tartalmaz.
        // 1 pont
        Map<String, String> fovarosOrszag = new HashMap<>();

        // A tartalma a főváros, ország pároknak a következő legyen:
        // "Wien", "Österreich"
        // "Budapest", "Magyarország"
        // "Ljubljana", "Slovenija"
        // 3 pont
        fovarosOrszag.put("Wien", "Österreich");
        fovarosOrszag.put("Budapest", "Magyarország");
        fovarosOrszag.put("Ljubljana", "Slovenija");

        // Írasd ki a főváros, ország párokat!
        // 1 pont
        System.out.println(fovarosOrszag);

        // Írad ki a fovarosOrszaga() metódussal, hogy mely ország fővárosa "Budapest"
        // 1 pont
        System.out.println(fovarosOrszaga(fovarosOrszag, "Budapest"));

        // Írad ki a fovarosOrszaga() metódussal, hogy mely ország fővárosa "Zagreb"
        // 1 pont
        System.out.println(fovarosOrszaga(fovarosOrszag, "Zagreb"));

        // Az ujFovarosOrszagPar() metódussal add hozzá a "Zagreb", "Hrvatska" párt a fővárosok országok párokhoz
        // 1 pont
        ujFovarosOrszagPar(fovarosOrszag, "Zagreb", "Hrvatska");

        // A torolAdatPart() metódussal törld a "Ljubljana" főváros ország párt
        // 1 pont
        torolAdatPart(fovarosOrszag, "Ljubljana");

        // A torolAdatPart() metódussal törld a "Prag" főváros ország párt
        // kezeld a felmerülő hibát és írd ki a hibát
        // 3 pont
        torolAdatPart(fovarosOrszag, "Prag");

        // Írasd ki a főváros, ország párokat!
        // 1 pont
        System.out.println(fovarosOrszag);
    }

    public static void ujElemHozzaadasa(List<String> list, String elem){
        list.add(elem);
    }

    /**
     * ujElemHozzaadasa() - egy elemet ad hozzá a megadott listához
     * @param list a lista, melyhez hozzá kell adni az elemet
     * @param elem az új elem
     */
    // 3 pont

    public static void torolElemet(List<String> list, String elem){
        list.remove(elem);
    }
    /**
     * torolElemet() - a megadott listából törli a megadott elemet
     * @param list a lista, melyből törölni kell az elemet
     * @param elem a törlendő érték
     */
    // 3 pont

    public static String fovarosOrszaga(Map<String, String> countries, String capital){
        if(countries.containsKey(capital)){
            return countries.get(capital) + " fővárosa " + capital;
        }else {
            return capital + " nincs az adatok között";
        }
    }

    /**
     * fovarosOrszaga() - a megadott főváros, ország párok és főváros adatokra visszaadja az osztágot és a fővárost,
     * vagy visszaadja, hogy az adott főváros nincs az adatai között.
     * @param countries a főváros ország párok
     * @param capital a főváros
     * @return "country fővárosa capital", ha a párok között szerepel a főváros, egyébként
     * capital nincs az adatok között.
     * Példa:
     * England fővárosa London.
     * London nincs az adatok között.
     */
    // 3 pont


    public static void ujFovarosOrszagPar(Map<String, String> coutries, String capital, String country){
        coutries.put(capital, country);
    }

    /**
     * ujFovarosOrszagPar() - A coutries-hoz hozzáadja a főváros ország (capital country) párt.
     * @param coutries a főváros ország párok
     * @param capital a főváros neve
     * @param country az ország neve
     */
    // 3 pont


    public static void torolAdatPart(Map<String, String> coutries, String capital){
        if(coutries.containsKey(capital)){
            coutries.remove(capital);
        }else{
            throw new IllegalArgumentException("nincs " + capital + " főváros az adatok között");
        }
    }

    /**
     * torolAdatPart() - A coutries főváros ország adatpárok közül törli a capital főváros ország adatpárt, ha szerepel benne.
     * Ha nem szerepel benne, akkor "Nincs " + capital + " főváros az adatok között" hibát dob.
     * @param coutries a főváros ország adatpárok
     * @param capital a főváros neve
     * @throws IllegalArgumentException
     */
    // 5 pont


}