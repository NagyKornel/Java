import java.util.*;

public class CollectionsDolgozat {

    public static void main(String[] args) {

        // Hozz létre egy változót, amely a karácsonyi
        // italok bevásárlólistájának elemeit tárolja.
        // 1 pont
        List<String> lista = new ArrayList<>();

        // Tartalmazza az alábbi adatokat:
        // "Narancslé", "Almalé", "Ásványvíz", "Forró csokoládé"
        // 2 pont
        lista.add("Narancslé");
        lista.add("Almalé");
        lista.add("Ásványvíz");
        lista.add("Forró csokoládé");


        // Írasd ki a bevásárlólista elemeit!
        // 1 pont
        System.out.println(lista);

        // Add hozzá a "Szőlőlé", "Gyömbérsör" és "Limonádé" értékeket
        // a hozzaadItal() metódussal!
        // 3 pont
        hozzaadItal(lista, "Szőlőlé");
        hozzaadItal(lista, "Gyömbérsör");
        hozzaadItal(lista, "Limonádé");

        // Írasd ki a bevásárlólista elemeit!
        // 1 pont
        System.out.println(lista);

        // Töröld a bevásárlólistából az "Almalé" elemet
        // a torolItal() metódussal!
        // 1 pont
        torolItal(lista, "Almalé");

        // Írasd ki a bevásárlólista elemeit!
        // 1 pont
        System.out.println(lista);

        // Hozz létre egy változót, amely egy koktél
        // összetevőit és azok mennyiségét tárolja!
        // 1 pont
        Map<String, Integer> coctails = new HashMap<String, Integer>();

        // A tartalma a következő legyen:
        // "Narancslé", 100
        // "Ananászlé", 150
        // "Citromlé", 30
        // 3 pont
        coctails.put("Narancslé", 100);
        coctails.put("Ananászlé", 150);
        coctails.put("Citromlé", 30);

        // Írasd ki a koktél összetevőit és mennyiségeit!
        // 1 pont
        System.out.println(coctails);

        // Írasd ki a osszetevoMennyisege() metódussal,
        // hogy mennyi narancslé szükséges a koktél elkészítéséhez!
        // 1 pont
        osszetevoMennyisege(coctails, "Narancslé");

        // Írasd ki a osszetevoMennyisege() metódussal,
        // hogy mennyi almalé szükséges a koktél elkészítéséhez!
        // 1 pont
        osszetevoMennyisege(coctails, "Almalé");

        // Az ujOsszetevo() metódussal add hozzá a
        // "Grenadine szirup", 20 párt a koktél összetevőihez!
        // 1 pont
        ujOsszetevo(coctails, "Grenadine szirup", 20);

        // A torolOsszetevot() metódussal töröld a "Citromlé"
        // összetevőt a koktélból!
        // 1 pont
        torolOsszetevot(coctails, "Citromlé");

        // A torolOsszetevot() metódussal próbáld törölni az
        // "Almalé" összetevőt a koktélból!
        // Kezeld a felmerülő hibát, és írd ki a hibaüzenetet!
        // 3 pont
        torolOsszetevot(coctails, "Almalé");

        // Írasd ki a koktél összetevőit és mennyiségeit!
        // 1 pont
        System.out.println(coctails);
        }

    /**
    * hozzaadItal() - egy italt ad hozzá a megadott bevásárlólistához.
    *
    * @param list a bevásárlólista, amelyhez hozzá kell adni az elemet
    * @param drink az új ital neve
    */
    // 3 pont
        public static void hozzaadItal(List<String> list, String drink){
            list.add(drink);
        }

    /**
    * torolItal() - a megadott bevásárlólistából törli az italt.
    *
    * @param list a bevásárlólista, amelyből törölni kell az elemet
    * @param drink a törlendő ital neve
    */
    // 3 pont
        public static void torolItal(List<String> list, String drink){
            list.remove(drink);
        }

    /**
    * osszetevoMennyisege() - visszaadja a megadott koktél-összetevő
    * mennyiségét, vagy jelzi, ha az összetevő nem szerepel a koktélban.
    *
    * @param ingredients a koktél összetevőit és mennyiségeit tároló Map
    * @param ingredient a keresett összetevő neve
    * @return az összetevő mennyisége, ha szerepel a koktélban,
    * egyébként az ingredient + " nem szerepel a koktélban" szöveg.
    *
    * Példa:
    * Narancslé mennyisége: 100 ml
    * Almalé nem szerepel a koktélban.
    */
    // 3 pont
        public static void osszetevoMennyisege(Map<String, Integer> ingredients, String ingredient){
            if (ingredients.containsKey(ingredient)){
                System.out.println(ingredients.get(ingredient) + "ml");
            }
            else{ System.out.println(ingredient + " nem szerepel a koktélban!");}
        }

    /**
    * ujOsszetevo() - hozzáadja az új összetevőt és annak mennyiségét a Map-hez.
    *
    * @param ingredients a koktél összetevőit és mennyiségeit tároló Map
    * @param ingredient az összetevő neve
    * @param amount az összetevő mennyisége
    */
    // 3 pont
        public static void ujOsszetevo(Map<String, Integer> ingredients, String ingredient, Integer amount){
            ingredients.put(ingredient, amount);
        }

    /**
    * torolOsszetevot() - törli a megadott összetevőt a koktélból.
    * Ha az összetevő nem szerepel a koktélban, akkor
    * "Nincs " + ingredient + " összetevő a koktélban"
    * hibaüzenettel IllegalArgumentException kivételt dob.
    *
    * @param ingredients a koktél összetevőit és mennyiségeit tároló Map
    * @param ingredient a törlendő összetevő neve
    * @throws IllegalArgumentException
    */
    // 5 pont
        public static void torolOsszetevot(Map<String, Integer> ingredients, String ingredient) throws IllegalArgumentException{
            if(ingredients.containsKey(ingredient)){
                ingredients.remove(ingredient);
            }
            else{
                throw new IllegalArgumentException("Nincs " + ingredient + " összetevő a koktélban");
            }
        }

}