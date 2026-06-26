import java.util.*;

public class alphabet {
    static final Scanner input = new Scanner(System.in); 
    public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Integer> list = new ArrayList<Integer>();
        int x=52;
        int cpt = 0;
        System.out.println("nombre de boucle");
        int i = input.nextInt();
        input.nextLine();
        int y = 0;
        while (y<i) {
            list.add(x);
            int u = (random.nextInt(26)+1);
            // if (list.size() == 2) {
            //     while(u == list.get(y) || u == list.get(y-1)  ){
            //         u = (random.nextInt(12)+1);
            //     }
            // }
            if (y == 5) {
                while(u == list.get(y) || u == list.get(y-1) || u == list.get(y-2) || u == list.get(y-3)  ){
                    u = (random.nextInt(12)+1);
                }
            }
            if (y > 5) {
                while(u == list.get(y) || u == list.get(y-1) || u == list.get(y-2)  ){
                    u = (random.nextInt(12)+1);
                }
            }
            if (y == 4) {
                while(u == list.get(y) || u == list.get(y-1) || u == list.get(y-2) || u == list.get(y-3) || u == list.get(y-4) ){
                    u = (random.nextInt(12)+1);
                }
            }
            if(u==x){
                while(u==x){
                    u = (random.nextInt(12)+1);
                }
            }
            
            if(histoalpha(u)){
                cpt = cpt +1;
            }
            // gradehisto(u);
            y++;
            x=u;
        }
        System.out.println("score : " + cpt + " sur " + i);
    }


    public static boolean histoalpha(int u){
        boolean rep = false;
        String a ="";
        if (u ==1) {
            System.out.println("a");
            a = input.nextLine();
            if (a.equalsIgnoreCase("alpha")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: alpha");
                rep = false;
            }
        }
        if (u ==2) {
            System.out.println("b");
            a = input.nextLine();
            if (a.equalsIgnoreCase("bravo")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: bravo");
                rep = false;
            }
        }
        if (u ==3) {
            System.out.println("c");
            a = input.nextLine();
            if (a.equalsIgnoreCase("charlie")) {
               rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: charlie");
                rep = false;
            }
        }
        if (u ==4) {
            System.out.println("d");
            a = input.nextLine();
            if (a.equalsIgnoreCase("delta")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: delta");
                rep = false;
            }
        }
        if (u ==5) {
            System.out.println("e");
            a = input.nextLine();
            if (a.equalsIgnoreCase("echo")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: echo");
                rep = false;
            }
        }
        if (u ==6) {
            System.out.println("f");
            a = input.nextLine();
            if (a.equalsIgnoreCase("foxtrott") || a.equalsIgnoreCase("foxtrot")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: foxtrot ou foxtrott");
                rep = false;
            }
        }
        if (u ==7) {
            System.out.println("g");
            a = input.nextLine();
            if (a.equalsIgnoreCase("golf")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: golf");
                rep = false;
            }
        }
        if (u ==8) {
            System.out.println("h");
            a = input.nextLine();
            if (a.equalsIgnoreCase("hotel")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: hotel");
                rep = false;
            }
        }
        if (u ==9) {
            System.out.println("i");
            a = input.nextLine();
            if (a.equalsIgnoreCase("india")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: india");
                rep = false;
            }
        }
        if (u ==10) {
            System.out.println("j");
            a = input.nextLine();
            if (a.equalsIgnoreCase("juliette") || a.equalsIgnoreCase("juliett")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: juliette ou juliett");
                rep = false;
            }
        }
        if (u ==11) {
            System.out.println("k");
            a = input.nextLine();
            if (a.equalsIgnoreCase("kilo")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: kilo");
                rep = false;
            }
        }
        if (u ==12) {
            System.out.println("l");
            a = input.nextLine();
            if (a.equalsIgnoreCase("lima")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: lima");
                rep = false;
            }
        }
        if (u ==13) {
            System.out.println("m");
            a = input.nextLine();
            if (a.equalsIgnoreCase("mike")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: mike");
                rep = false;
            }
        }
        if (u ==14) {
            System.out.println("n");
            a = input.nextLine();
            if (a.equalsIgnoreCase("november")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: november");
                rep = false;
            }
        }
        if (u ==15) {
            System.out.println("o");
            a = input.nextLine();
            if (a.equalsIgnoreCase("Oscar")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: oscar");
                rep = false;
            }
        }
        if (u ==16) {
            System.out.println("p");
            a = input.nextLine();
            if (a.equalsIgnoreCase("papa")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: papa");
                rep = false;
            }
        }
        if (u ==17) {
            System.out.println("q");
            a = input.nextLine();
            if (a.equalsIgnoreCase("quebec")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: quebec");
                rep = false;
            }
        }
        if (u ==18) {
            System.out.println("r");
            a = input.nextLine();
            if (a.equalsIgnoreCase("romeo")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: romeo");
                rep = false;
            }
        }
        if (u ==19) {
            System.out.println("s");
            a = input.nextLine();
            if (a.equalsIgnoreCase("sierra")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: sierra");
                rep = false;
            }
        }
        if (u ==20) {
            System.out.println("t");
            a = input.nextLine();
            if (a.equalsIgnoreCase("tango")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: tango");
                rep = false;
            }
        }
        if (u ==21) {
            System.out.println("u");
            a = input.nextLine();
            if (a.equalsIgnoreCase("uniform")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: uniform");
                rep = false;
            }
        }
        if (u ==22) {
            System.out.println("v");
            a = input.nextLine();
            if (a.equalsIgnoreCase("Victor")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: victor");
                rep = false;
            }
        }
        if (u ==23) {
            System.out.println("w");
            a = input.nextLine();
            if (a.equalsIgnoreCase("whiskey")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: whiskey");
                rep = false;
            }
        }
        if (u ==24) {
            System.out.println("x");
            a = input.nextLine();
            if (a.equalsIgnoreCase("xray")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: xray");
                rep = false;
            }
        }
        if (u ==25) {
            System.out.println("y");
            a = input.nextLine();
            if (a.equalsIgnoreCase("yankee")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: yankee");
                rep = false;
            }
        }
        if (u ==26) {
            System.out.println("z");
            a = input.nextLine();
            if (a.equalsIgnoreCase("zulu")) {
                rep = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: zulu");
                rep = false;
            }
        }

        return rep;
    }
}