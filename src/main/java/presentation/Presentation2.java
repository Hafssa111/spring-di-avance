package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
public class Presentation2 {
    public static void main(String[] args) {
        // Création du contexte Spring avec annotation
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        // Activation du profil dev pour tester DaoImpl2
        ctx.getEnvironment().setActiveProfiles("dev");   // -> DaoImpl2 (150) => 300

        // Choix 2 (propriété externe) : laisser les profils vides,
        // PropertyDrivenConfig créera un bean "dao" selon app.properties

        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        System.out.println("Résultat = " + metier.calcul());
        ctx.close();
    }
}
