package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("dao2")
@Profile("dev")
public class DaoImpl2 implements IDao {
    @Override
    public double getValue() {
        // Retourne 150.0 comme spécifié dans le TP
        return 150.0;
    }
}
