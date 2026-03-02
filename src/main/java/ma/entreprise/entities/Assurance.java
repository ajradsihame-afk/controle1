package ma.entreprise.entities;

import javax.persistence.*;
import java.util.List;

@Entity
@NamedQuery(name = "FindByType" , query = "from Assurance a where a.type = :assuranceType")
public class Assurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String type;
    private Double montant;
    private String couverture;
    @OneToMany(mappedBy = "assurance", fetch = FetchType.LAZY)
    private List<Contrat> contrats;
    public Assurance() {
    }

    public Assurance(String type, String couverture) {
        this.type = type;
        this.couverture = couverture;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public String getCouverture() {
        return couverture;
    }

    public void setCouverture(String couverture) {
        this.couverture = couverture;
    }

    public void create() {
    }
}
