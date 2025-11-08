package knk.hibernate;

public class Reservationss {
    private String nomPassager;
    private String depart;
    private String arrivee;
    private String methodePaiement;

    public Reservationss(String nomPassager, String depart, String arrivee, String methodePaiement) {
        this.nomPassager = nomPassager;
        this.depart = depart;
        this.arrivee = arrivee;
        this.methodePaiement = methodePaiement;
    }

    public Reservationss(String nomPassager, String depart, String arrivee) {
        this(nomPassager, depart, arrivee, "");
    }

    public String getNomPassager() {
        return nomPassager;
    }

    public String getDepart() {
        return depart;
    }

    public String getArrivee() {
        return arrivee;
    }

    public String getPaiement() {
        return methodePaiement;
    }

    public void setMethodePaiement(String methodePaiement) {
        this.methodePaiement = methodePaiement;
    }

    @Override
    public String toString() {
        return "Réservation: " + nomPassager + ", Vol: " + depart + " → " + arrivee + ", Paiement: " + methodePaiement;
    }
}
