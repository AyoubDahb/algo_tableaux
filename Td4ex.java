
import java.awt.SystemTray;
import java.util.Scanner;

public class Td4ex {

    static Scanner sc = new Scanner(System.in);

    public static int[] saisieTableau() {
        System.out.print("Entrer la taille du tableau: ");
        int taille = sc.nextInt();
        return saisieTableau(taille);
    }

    public static int[] saisieTableau(int taille) {
        int[] t = new int[taille];
        saisieTableau(t);
        return t;
    }

    public static void saisieTableau(int[] t) {
        for (int i = 0; i < t.length; i++) {
            System.out.print("Entrer l'élement t[" + i + "]: ");
            t[i] = sc.nextInt();
        }
    }

    public static int[] initAleatoireTableau(int taille) {
        int[] t = new int[taille];
        for (int i = 0; i < taille; i++) {
            t[i] = (int) (Math.random() * taille); // t[i] = un nombre random dans [0,taille[
        }
        return t;
    }

    public static void afficheTableau(int[] t) {
        afficheTableau(t, t.length);
    }

    public static void afficheTableau(int[] t, int nb) {
        for (int i = 0; i < nb; i++) {
            System.out.print(t[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        exo7();
    }

    static void exo1() {
        int[] t = saisieTableau();
        int max = t[0];

        for (int i = 0; i < t.length; i++) {
            if (t[i] > max) {
                max = t[i];
            }
        }
        System.out.println(max);

    }

    static void exo2() {
        int[] t = new int[32];
        int n = sc.nextInt();
        int i = 0;

        // Remplissage du tableau avec les bits, arrête si n devient 0
        while (n > 0) {
            t[i++] = n % 2;
            n = n / 2;
        }

        // Si n était 0 dès le départ, affiche juste 0
        if (i == 0) {
            System.out.print(0);
            return;
        }

        // Affichage inverse des bits significatifs
        for (int j = i - 1; j >= 0; j--) {
            System.out.print(t[j]);
        }
    }

    static void exo3() {
        int[] t = saisieTableau(); // Le tableau doit être trié pour que la recherche binaire fonctionne
        int n = sc.nextInt();
        boolean present = false;

        int debut = 0;
        int fin = t.length - 1;

        while (debut <= fin) {
            int milieu = (debut + fin) / 2;

            if (t[milieu] == n) {
                present = true;
                break;
            } else if (n < t[milieu]) {
                fin = milieu - 1;
            } else {
                debut = milieu + 1;
            }
        }

        if (present) {
            System.out.println("chiffre présent");
        } else {
            System.out.println("chiffre non présent");
        }
    }

    static void exo4() {
        int[] t = saisieTableau();
        boolean rep = true;

        for (int i = 1; i < t.length; i++) {
            if (t[i] < t[i - 1]) {
                rep = false;
                break;
            }
        }
        if (rep) {
            System.out.println("tableau croissant");
        } else {
            System.out.println("tableau non croissant");
        }
    }

    static void exo5() {
        int n = sc.nextInt();          // degré du polynôme
        int x = sc.nextInt();          // valeur où évaluer
        int[] t = saisieTableau(n + 1);  // coefficients du polynôme

        int resultat = 0;
        // On parcourt les coefficients de degré élevé vers degré 0
        for (int i = n; i >= 0; i--) {
            resultat = resultat * x + t[i];
        }

        System.out.println(resultat);
    }

    static void exo6() {
        int max = sc.nextInt();
        boolean[] premiers = new boolean[max + 1];

        premiers[0] = true;
        premiers[1] = true;

        int limite = (int) Math.sqrt(max);

        for (int i = 2; i < limite; i++) {
            for (int j = i * i; j < premiers.length; j += i) {

                premiers[j] = true;

            }

        }

        for (int i = 2; i <= max; i++) {
            if (premiers[i] == false) {
                System.out.println(i);
            }
        }

    }

    static void exo7() {
        int[] t = saisieTableau();
        int max = t[0];
        int indDebut = 0;
        int indTempDebut = 0 ;
        int indFin = 0;
        int sommeCourante = t[0];

        for (int i = 1; i < t.length; i++) {

            if (t[i]> sommeCourante+ t[i]) {
                sommeCourante = t[i];
                indTempDebut = i;
                
            }
            else{
                sommeCourante += t[i];
            }
            if(sommeCourante>max){
                max =sommeCourante;
                indDebut = indTempDebut;
                indFin = i;
            }

        }
        System.out.println("indice debut :" + indDebut +" indice fin : " + indFin + " max : " + max );
    }

    static void exo8() {

    }

    static void exo9() {

    }
}
