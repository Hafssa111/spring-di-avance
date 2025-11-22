package presentation;

import metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao", "metier"})
public class Presentation2 {
    public static void main(String[] args) {
        // Création du contexte Spring avec annotation
        ApplicationContext context = new AnnotationConfigApplicationContext(Presentation2.class);
        
        // Récupération des deux implémentations de IMetier
        IMetier metier1 = context.getBean("metier", IMetier.class);  // Utilise DaoImpl
        IMetier metier2 = context.getBean("metierV2", IMetier.class); // Utilise DaoImpl2
        
        // Affichage des résultats
        System.out.println("Résultat avec DaoImpl (100.0 * 2) = " + metier1.calcul());
        System.out.println("Résultat avec DaoImpl2 (150.0 * 2) = " + metier2.calcul());
    }
}
