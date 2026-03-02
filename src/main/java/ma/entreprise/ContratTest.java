package ma.entreprise;

import ma.entreprise.entities.Assurance;
import ma.entreprise.entities.Client;
import ma.entreprise.entities.Contrat;
import ma.entreprise.entities.StatutContrat;
import ma.entreprise.service.ContratService;

public class ContratTest {
    public static void main(String[] args) {

ContratService cts = new ContratService();
Contrat ct1 = new Contrat();
        for(Contrat c : cts.FindByCinClient(ct1.))
            System.out.println(ct1.getId());
        for(Contrat c : cts.FindByTypeAssurance(ct1.getAssurance()))
            System.out.println(ct1.getId());

}
}