package ma.entreprise.entities;

import javax.persistence.*;
import java.util.Date;
@Entity
@NamedQuery(name= "FindByCinClient" , query = "from Contrat c where c.client.cin = :cin")
@NamedQuery(name= "FindByTypeAssurance" , query = "from Contrat c where c.assurance.type = :type")
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date DateDebut;
    private Date DateFin;
    @Enumerated(value = EnumType.STRING)
    private StatutContrat statut;
    @ManyToOne
    private Client client;
    @ManyToOne
    private Assurance assurance;

    public Contrat() {
    }

    public Contrat(StatutContrat statut, Client client, Assurance assurance) {

        this.statut = statut;
        this.client = client;
        this.assurance = assurance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return DateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        DateDebut = dateDebut;
    }

    public Date getDateFin() {
        return DateFin;
    }

    public void setDateFin(Date dateFin) {
        DateFin = dateFin;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }


}
