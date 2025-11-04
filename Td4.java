
import java.util.Scanner;

public class Td4 {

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
        exoSupp();
    }

    static void exo1() {
        int t[] = saisieTableau();
        int max = t[0];
        for (int i = 0; i < t.length; i++) {
            if (max < t[i]) {
                max = t[i];
            }

        }
        System.out.println(max);
    }

    static void exo2() {
        int[] t = new int[32];
        int n = sc.nextInt();
        int i = 0;

        while (n > 0) {
            t[i] = n % 2;
            n = n / 2;
            i++;
        }

        for (int j = i - 1; j >= 0; j--) {
            System.out.print(t[j]);
        }

    }

    static void exo3() {
        int t[] = saisieTableau();
        int n = sc.nextInt();
        boolean trouve = false;
        for (int i = 0; i < t.length; i++) {
            if (t[i] == n) {
                trouve = true;
                break;
            }
        }
        if (trouve) {
            System.out.println("Le chiffre " + n + " appartient au tableau");
        } else {
            System.out.println("Le chiffre " + n + " n'appartient pas au tableau");
        }

    }

    static void exo4() {
        int t[] = saisieTableau();
        boolean croissant = true;
        for (int i = 0; i < t.length - 1; i++) {
            if (t[i] > t[i + 1]) {
                croissant = false;
                break;
            }
        }
        if (croissant == true) {
            System.out.println("Le tableau est croissant");
        } else {
            System.out.println("Le tableau n'est pas croissant");
        }

    }

    static void exo5() {
        System.out.println("Saisie du polynôme");
        int[] t = saisieTableau(); // saisie des coefficients du polynôme
        System.out.print("Entrer la valeur de x pour évaluer le polynôme : ");
        int x = sc.nextInt();

        double somme = 0;

        for (int i = 0; i < t.length; i++) {
            somme += t[i] * Math.pow(x, i);
        }

        System.out.println("La valeur du polynôme pour x = " + x + " est : " + somme);
    }

    static void exo6() {
        int max = sc.nextInt();
        boolean[] premiers = new boolean[max + 1];
        // Initialisation manuelle du tableau
        for (int i = 0; i <= max; i++) {
            premiers[i] = true;
        }

        premiers[0] = false;
        premiers[1] = false;

        for (int p = 2; p * p <= max; p++) {
            if (premiers[p]) {
                for (int multiple = p * p; multiple <= max; multiple += p) {
                    premiers[multiple] = false;
                }
            }
        }

        System.out.println("Nombres premiers jusqu'à " + max + " :");
        for (int i = 2; i <= max; i++) {
            if (premiers[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    static void exo7() {
        int[] t = saisieTableau(); // saisie du tableau

        int sommeMax = t[0];
        int sommeCourante = t[0];
        int debut = 0, fin = 0, tempDebut = 0;

        for (int i = 0; i < t.length; i++) {
            sommeCourante += t[i];

            if (sommeCourante > sommeMax) {
                sommeMax = sommeCourante;
                debut = tempDebut;
                fin = i;
            }

            if (sommeCourante < 0) {
                sommeCourante = 0;
                tempDebut = i + 1; // on recommence après le i
            }
        }

        System.out.println("Somme maximale : " + sommeMax);
        System.out.print("Sous-tableau de somme maximale : ");
        for (int i = debut; i <= fin; i++) {
            System.out.print(t[i] + " ");
        }
        System.out.println("\nIndices : de " + debut + " à " + fin);
    }

    static void exo8() {
        int n = sc.nextInt();
        int[] t = new int[n];
        int lg = n;

        for (int i = 0; i < t.length; i++) {
            t[i] = 1;
        }

        while (lg != 1) {
            afficheTableau(t, lg);

            if (lg == 1) {
                break;
            }

            lg--;
            t[lg - 1]++;

            int nb = t[lg] - 1;

            while (--nb >= 0) {
                t[lg++] = 1;

            }

        }
        afficheTableau(t, lg);

    }

    static void exoSupp() {
        int n = sc.nextInt();
        int[] t = saisieTableau(n);
        int max = t[0];
        int min = t[0];
        double moyenne = 0;
        int nb = 0;

        for (int i = 0; i < t.length; i++) {

            moyenne += t[i];

            if (t[i] > max) {
                max = t[i];
            }
            if (t[i] < min) {
                min = t[i];
            }

        }
        moyenne = moyenne / n;

        for (int i = 0; i < t.length; i++) {
            if (t[i] > moyenne) {
                nb++;
            }
        }

        System.out.println("Moyenne = " + moyenne);
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
        System.out.println("Nombre de valeurs > moyenne = " + nb);

    }
}
