import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    private int id;
    private String nom;
    private String specialisation;
    private List<Cours> coursEnseignes;

    public Instructeur(int id, String nom, String specialisation) {
        this.id = id;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursEnseignes = new ArrayList<>(); // IMPORTANT
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getSpecialisation() {
        return specialisation;
    }


    public void ajouterCours(Cours c) {
        coursEnseignes.add(c);
        System.out.println("Cours '" + c.getTitre() + "' ajouté à " + nom);
    }


    public void afficherCours() {
        System.out.println("Cours enseignés par " + nom + " :");
        if (coursEnseignes.isEmpty()) {
            System.out.println("Aucun cours pour le moment.");
            return;
        }

        for (Cours c : coursEnseignes) {
            c.afficher();
        }
    }
}
