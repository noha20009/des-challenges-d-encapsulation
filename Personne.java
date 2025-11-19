public class Personne {
    String nom;
    int age;
    int Passeportid;
    Passeport passeport;

    public Personne(String nom, int age, int Passeportid) {
        this.nom = nom;
        this.age = age;
        this.Passeportid = Passeportid;

    }

    public void displayInfo() {
        System.out.println("le nom est " + nom);
        System.out.println("l'age est " + age);
        System.out.println("le Passeport ID est " + Passeportid);


    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public int getPasseportid() {
        return Passeportid;
    }


        public void assignerPasseport(Passeport p) {
            if (p == null) {
                System.out.println("Le passeport est invalide");
                return;
            }
            this.passeport = p;
            System.out.println("Le passeport " + p.getNumero() + " est assigné à " + nom);
        }


    }

