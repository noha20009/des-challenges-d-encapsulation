import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//   Passeport p= new Passeport(34, "marrocaine", 2040);
//   Personne personne=new Personne("nouhayla", 24, 21);
//        System.out.println(personne);
//
//                personne.assignerPasseport(p);
//                personne.displayInfo();
//            }
//        }


        public class Main {
            public static void main(String[] args) {


                Instructeur inst = new Instructeur(2, "nouhayla","java");


                Cours c1 = new Cours(2,"Java débutant", "ggg",2);
                Cours c2 = new Cours(4,"Programmation", "hhh",4);
                Cours c3 = new Cours(5,"Algorithmes", "kkkl",3);


                inst.ajouterCours(c1);
                inst.ajouterCours(c2);
                inst.ajouterCours(c3);

                System.out.println();


                inst.afficherCours();
            }
        }


