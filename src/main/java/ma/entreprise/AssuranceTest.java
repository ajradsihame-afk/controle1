package ma.entreprise;

import ma.entreprise.entities.Assurance;
import ma.entreprise.entities.Contrat;
import ma.entreprise.service.AssuranceService;

public class AssuranceTest {
    public static void main(String[] args) {
    AssuranceService as = new AssuranceService();
    Assurance as1 = new Assurance("ghiuhd","fgythi");
as.create(as1);
        for(Assurance a : as.FindByType(as1.getType()))
            System.out.println(as1.getId());
    }
}
