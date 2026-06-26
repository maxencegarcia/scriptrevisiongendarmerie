import javax.swing.*;

import java.util.*;

public class hymne {
    static final Scanner input = new Scanner(System.in); 
    public static void main(String[] args) {
        Random random = new Random();
        ArrayList<String> listeMots = new ArrayList<>(List.of(
            "Pour", "la", "patrie", "l'honneur", "et", "le", "droit",
            "Gendarme", "de", "France", "soldat", "de", "la", "loi",
            "Connétablie", "et", "maréchaussée",
            "Gendarme", "de", "France", "soldat", "de", "la", "paix",
            "Dans", "nos", "campagnes", "ou", "aux", "terres", "lointaines",
            "Dans", "nos", "brigades", "au", "GIGN",
            "Gendarmes", "mobile", "garde", "républicain",
            "Toujours", "unis", "vigilant", "serein",
            "Pour", "la", "patrie", "l'honneur", "et", "le", "droit",
            "Gendarme", "de", "France", "soldat", "de", "la", "loi",
            "Connétablie", "et", "maréchaussée",
            "Gendarme", "de", "France", "soldat", "de", "la", "paix",
            "Souvent", "à", "deux", "au", "bord", "d'une", "route",
            "Pour", "rassurer", "le", "citoyen", "qui", "doute",
            "La", "femme", "de", "France", "l'enfant", "qui", "appelle",
            "Toi", "l'étranger", "qui", "de", "loin", "nous", "hèle",
            "Pour", "la", "patrie", "l'honneur", "et", "le", "droit",
            "Gendarme", "de", "France", "soldat", "de", "la", "loi",
            "Connétablie", "et", "maréchaussée",
            "Gendarme", "de", "France", "soldat", "de", "la", "paix",
            "Loyaux", "fidèles", "à", "notre", "serment",
            "Rois", "empereurs", "et", "nos", "présidents",
            "Peuvent", "attester", "de", "nos", "engagements",
            "En", "guerre", "en", "paix", "tout", "au", "long", "des", "ans",
            "Pour", "la", "patrie", "l'honneur", "et", "le", "droit",
            "Gendarme", "de", "France", "soldat", "de", "la", "loi",
            "Connétablie", "et", "maréchaussée",
            "Gendarme", "de", "France", "soldat", "de", "la", "paix",
            "Étrangers", "à", "toutes", "les", "passions",
            "Nous", "protégeons", "la", "population",
            "Qui", "couronne", "les", "plus", "nobles", "actions",
            "Du", "corps", "le", "plus", "utile", "à", "la", "nation",
            "Pour", "la", "patrie", "l'honneur", "et", "le", "droit",
            "Gendarme", "de", "France", "soldat", "de", "la", "loi",
            "Connétablie", "et", "maréchaussée",
            "Gendarme", "de", "France", "soldat", "de", "la", "paix"
        ));



        ArrayList<String> listeMotstrou = new ArrayList<>(listeMots);

        for (int index = 0; index < 1; index++) {
            int u = random.nextInt(listeMots.size()-4);
            listeMotstrou.set(u, "...");
            listeMotstrou.set(u+1, "...");
            listeMotstrou.set(u+2, "...");
        }


        // System.out.println(listeMotstrou);
        System.out.println(String.join(" ", listeMotstrou));

        String rep = "";
        for (int i = 0; i < listeMotstrou.size(); i++) {
            if (listeMotstrou.get(i).matches("\\.\\.\\.")) {
                System.out.println("mot a " + i);
                rep = input.nextLine();
                listeMotstrou.set(i, rep);
                System.out.println(String.join(" ", listeMotstrou));

            }
        }
        if (listeMotstrou.equals(listeMots)) {
            System.err.println("egual");
        }
        else{System.out.println("\n pas egual \n");
            for (int i = 0; i < listeMotstrou.size(); i++) {
            if (!listeMotstrou.get(i).matches(listeMots.get(i))) {
                System.out.println("faux " + i + "\n mot correct " + listeMots.get(i) +"\n mot ecrit " + listeMotstrou.get(i) + "\n");
                System.out.println();
                
                // rep = input.nextLine();
                // listeMotstrou.set(i, rep);
                // System.out.println(String.join(" ", listeMotstrou));

            }
        }
            System.out.println(String.join(" ", listeMotstrou));
            System.out.println("\n \n \n");
            System.out.println(String.join(" ", listeMots));
        }

        // System.out.println("Nombre de mots : " + listeMots.size());
    }
}


