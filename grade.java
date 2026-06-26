import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class grade {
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
            int u = (random.nextInt(12)+1);
            if (list.size() > 3) {
                while(u == list.get(y) && u == list.get(y-1) && u == list.get(y-2)  ){
                    u = (random.nextInt(12)+1);
                }
            }
            if(u==x){
                while(u==x){
                    u = (random.nextInt(12)+1);
                }
            }
            
            if(gradehisto(u)){
                cpt = cpt +1;
            }
            // gradehisto(u);
            y++;
            x=u;
        }
        System.out.println("score : " + cpt + " sur " + i);
    }

    public static boolean gradehisto(int u){
        boolean verif = false;
        String n ="";
        JFrame fenetreActive = null;
        
        if (u==1) {
            fenetreActive = affiche("colonel");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("colonel")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: colonel");
                verif = false;
            }
        }
        if (u==2) {
            fenetreActive = affiche("lieutcolo");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("lieutenant colonel")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: lieutenant colonel");
                verif = false;
            }
        }
        if (u==3) {
            fenetreActive = affiche("chefesca");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("chef escadron") ||n.equalsIgnoreCase("commandant")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: commandant");
                verif = false;
            }
        }
        if (u==4) {
            fenetreActive = affiche("capi");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("capitaine")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: capitaine");
                verif = false;
            }
        }
        if (u==5) {
            fenetreActive = affiche("lieut");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("lieutenant")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: lieutenant");
                verif = false;
            }
        }
        if (u==6 ) {
            fenetreActive = affiche("souslieut");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("sous lieutenant")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: sous lieutenant");
                verif = false;
            }
        }
        if (u==7) {
            fenetreActive = affiche("major");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("major")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: major");
                verif = false;
            }
        }
        if (u==8) {
            fenetreActive = affiche("adjuc");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("adjudant chef")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: adjudant chef");
                verif = false;
            }
        }
        if (u==9) {
            fenetreActive = affiche("adju");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("adjudant")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: adjudant");
                verif = false;
            }
        }
        if (u==10) {
            fenetreActive = affiche("marechal");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("marechal des logis")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: marechal des logis");
                verif = false;
            }
        }
        if (u==11) {
            fenetreActive = affiche("gendarme");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("gendarme")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: gendarme");
                verif = false;
            }
        }
        if (u==12) {
            fenetreActive = affiche("gendarmesc");
            System.out.println("grade ?");
            n = input.nextLine();
            if (n.equalsIgnoreCase("gendarme sous contrat")) {
                verif = true;
            }else {
                System.out.println("C'est faux!");
                System.out.println("La bonne réponse est: gendarme sous contrat");
                verif = false;
            }
        }
        if (fenetreActive != null) {
            fenetreActive.dispose(); 
        }

        return verif;
    }
    public static JFrame affiche(String grade) {
        JFrame fenetre = new JFrame("Affichage de l'image");
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fenetre.setSize(400, 300);
        String cheminImage = "/home/debianfixe/Images/grade/" + grade + ".png";
        ImageIcon icone = new ImageIcon(cheminImage);
        JLabel labelImage = new JLabel(icone);
        fenetre.add(labelImage);
        fenetre.setLocationRelativeTo(null); 
        fenetre.setFocusableWindowState(false); 
        fenetre.setAlwaysOnTop(true);  
        fenetre.setVisible(true);
        return fenetre;
    }
}