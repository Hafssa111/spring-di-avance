package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;

@Component("metier")
public class MetierImpl implements IMetier {
    @Autowired
    private IDao dao;
    
    public void setDao(IDao dao) {
        this.dao = dao;
    }
    
    @PostConstruct
    private void init() {
        System.out.println("[TRACE] DAO injecté = " + dao.getClass().getSimpleName());
    }
    
    @Override
    public double calcul() {
        // Retourne la valeur du DAO multipliée par 2
        return dao.getValue() * 2;
    }
}
