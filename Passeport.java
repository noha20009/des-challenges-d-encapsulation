public class Passeport {
    int numero;
    String nationalite;
    int dateExpiration;

         public Passeport(int numero, String nationalite, int dateExpiration){
             this.numero=numero;
             this.nationalite=nationalite;
             this.dateExpiration=dateExpiration;

         }

    public int getNumero() {
        return numero;
    }

    public String getNationalite() {
        return nationalite;
    }

    public int getDateExpiration() {
        return dateExpiration;
    }
}
