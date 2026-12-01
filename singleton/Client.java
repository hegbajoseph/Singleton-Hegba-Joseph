package singleton;

public class Client {

    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        System.out.println("s1 et s2 sont le meme objet : " + (s1 == s2));

        // new Singleton() est impossible : le constructeur est prive

        s1.x = 4;
        s1.y = 6;

        System.out.println("Affichage via s1 :");
        s1.affiche();
        System.out.println("Affichage via s2 :");
        s2.affiche();

        System.out.println("Somme = " + s1.somme(s1.x, s1.y));
        System.out.println("Moyenne = " + s1.moyenne(s1.x, s1.y));
        System.out.println("Produit = " + s1.Produit(s1.x, s1.y));
    }
}