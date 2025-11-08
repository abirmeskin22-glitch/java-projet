package knk.hibernate;

import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nom_passager")
    private String nomPassager;

    @Column(name = "depart")
    private String depart;

    @Column(name = "arrivee")
    private String arrivee;

    @Column(name = "compagnie")
    private String compagnie;

    @Column(name = "date_depart")
    private LocalDate dateDepart;

    @Column(name = "heure_depart")
    private LocalTime heureDepart;

    @Column(name = "methode_paiement")
    private String methodePaiement;

    
    public Reservation() {}

    public Reservation(String nomPassager, String depart, String arrivee, String compagnie, LocalDate dateDepart, LocalTime heureDepart) {
        this.nomPassager = nomPassager;
        this.depart = depart;
        this.arrivee = arrivee;
        this.compagnie = compagnie;
        this.dateDepart = dateDepart;
        this.heureDepart = heureDepart;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomPassager() { return nomPassager; }
    public void setNomPassager(String nomPassager) { this.nomPassager = nomPassager; }

    public String getDepart() { return depart; }
    public void setDepart(String depart) { this.depart = depart; }

    public String getArrivee() { return arrivee; }
    public void setArrivee(String arrivee) { this.arrivee = arrivee; }

    public String getCompagnie() { return compagnie; }
    public void setCompagnie(String compagnie) { this.compagnie = compagnie; }

    public LocalDate getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }

    public LocalTime getHeureDepart() { return heureDepart; }
    public void setHeureDepart(LocalTime heureDepart) { this.heureDepart = heureDepart; }

    public String getMethodePaiement() { return methodePaiement; }
    public void setMethodePaiement(String methodePaiement) { this.methodePaiement = methodePaiement; }
}