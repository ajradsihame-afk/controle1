package ma.entreprise;

import ma.entreprise.entities.Client;
import ma.entreprise.service.ClientService;

public class ClientTest {
    public static void main(String[] args) {
    ClientService cs = new ClientService();
Client c1 = new Client("dyhi","ajrad","sihame","sihame@gmail.com","066639G517");
Client c2 = new Client("dtyf","fyguj","rypog","lina@gmail.com","0666543256");

        cs.create(c1);

    }
}
