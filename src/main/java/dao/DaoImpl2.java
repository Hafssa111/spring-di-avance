package dao;

import org.springframework.stereotype.Component;

@Component("dao2")
public class DaoImpl2 implements IDao {
    @Override
    public double getValue() {
        // Retourne 150.0 comme spécifié dans le TP
        return 150.0;
    }
}
