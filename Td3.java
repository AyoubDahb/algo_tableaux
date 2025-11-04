
import com.sun.source.doctree.SystemPropertyTree;
import java.util.Scanner;
import javax.naming.NamingException;
import javax.swing.text.StyledEditorKit;

public class Td3 {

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
        exo4();
    }

    static void exo1() {
        String str = sc.nextLine();
        int count = 0;
        boolean dansMot = false;

        for (int i = 0; i < str.length(); i++) {

            if (Character.isWhitespace(str.charAt(i))) {
                dansMot = false;
            } else if (dansMot == false) {

                count++;
                dansMot = true;

            }

        }
        System.out.println(count);

    }

    static void exo2() {
        String str = sc.nextLine();
        char c = sc.next().charAt(0);
        boolean dansMot = false;
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                System.out.println(i);
                count++;
            }
        }
        if (count == 0) {
            System.out.println(-1);
        }

    }

    static void exo3() {
        StringBuilder str = new StringBuilder();
        String line = sc.nextLine();

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                str.append(Character.toLowerCase(ch));
            }
        }

        StringBuilder reverse = new StringBuilder();

        str.toString();
        reverse.append(str).toString();
        reverse.reverse();

        if (str.toString().equals(reverse.toString())) {
            System.out.println("c'est un palindrome");
        } else {
            System.out.println("faux");
        }

    }

    static void exo4() {

        StringBuilder str = new StringBuilder();
        String line = sc.nextLine();
        char c = sc.next().charAt(0);
         char target = Character.toLowerCase(c);

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (Character.toLowerCase(ch) !=target ){
                str.append(ch);
            }
        }

        System.out.println(str);



    }

    static void exo5() {

        String str = sc.nextLine();
        int indDeb = 0;
        int indFin = 0;
        int  debut = 0;
        int fin =1;

        for(int i = 0 ; i< str.length();i++){
            if(i == debut){
                
            }

            
        }

    }

    static void exo6() {

    }

    static void exo7() {

    }

    static void exo8() {

    }

    static void exoSupp() {

    }
}
