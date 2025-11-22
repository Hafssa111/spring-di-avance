package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metierV2")
public class MetierImplV2 implements IMetier {
    
    @Autowired
    @Qualifier("dao2")  // Utilise l'implémentation DaoImpl2 (retourne 150.0)
    private IDao dao;
    
    public void setDao(IDao dao) {
        this.dao = dao;
    }
    
    @Override
    public double calcul() {
        // Retourne la valeur du DAO multipliée par 2
        return dao.getValue() * 2;
    }
}
