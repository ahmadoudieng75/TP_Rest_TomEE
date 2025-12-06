package m1sir;

import java.util.ArrayList;
import java.util.List;

public class BanqueService {
    static List<Compte> listcp = new ArrayList<Compte>();
    
    static {
        listcp.add(new Compte(1, Math.random() * 10000));
        listcp.add(new Compte(2, Math.random() * 10000));
    }

    public BanqueService() {
        // Constructeur vide
    }

    public double conversion(double mt) {
        return mt * 655;
    }

    public Compte getCompte(long cpt) {
        int obj = 0;
        for (int i = 0; i < listcp.size(); i++) {
            if (listcp.get(i).getNumero() == cpt)
                obj = i;
        }
        return listcp.get(obj);
    }

    public List<Compte> getComptes() {
        return listcp;
    }

    public void addCompte(Compte compte) {
        listcp.add(compte);
    }
}