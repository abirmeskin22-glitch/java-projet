package knk.hibernate;

import java.util.Date;

public class Vol {
    private String nomPassager;
    private String depart;
    private String arrivee;
    private String compagnie;
    private Date dateDepart;
    private Date heureDepart;
    private double prix;

    public Vol(String nomPassager, String depart, String arrivee, String compagnie, Date dateDepart, Date heureDepart, double prix) {
        this.nomPassager = nomPassager;
        this.depart = depart;
        this.arrivee = arrivee;
        this.compagnie = compagnie;
        this.dateDepart = dateDepart;
        this.heureDepart = heureDepart;
        this.prix = prix;
    }
    public String getNomPassager() {
        return nomPassager;
    }

    public void setNomPassager(String nomPassager) {
        this.nomPassager = nomPassager;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public String getArrivee() {
        return arrivee;
    }

    public void setArrivee(String arrivee) {
        this.arrivee = arrivee;
    }

    public String getCompagnie() {
        return compagnie;
    }

    public void setCompagnie(String compagnie) {
        this.compagnie = compagnie;
    }

    public Date getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(Date dateDepart) {
        this.dateDepart = dateDepart;
    }

    public Date getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(Date heureDepart) {
        this.heureDepart = heureDepart;
    }

    public double getPrix() { return prix; }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String toString() {
        return nomPassager + "," + depart + "," + arrivee + "," + compagnie + "," + dateDepart + "," + heureDepart + "," + prix;
    }
}
