package metier;

import dao.IDao;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class MetierImplTest {
    
    private MetierImpl metier;
    
    @Mock
    private IDao daoMock1;
    
    @Mock
    private IDao daoMock2;
    
    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        metier = new MetierImpl();
        metier.setDao(daoMock1);
        
        // Configuration des mocks
        when(daoMock1.getValue()).thenReturn(100.0);
        when(daoMock2.getValue()).thenReturn(42.0);
        
        // Injection du deuxième DAO via la réflexion pour le test
        try {
            java.lang.reflect.Field field = MetierImpl.class.getDeclaredField("dao2");
            field.setAccessible(true);
            field.set(metier, daoMock2);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'injection du deuxième DAO", e);
        }
    }
    
    @Test
    public void testCalcul() {
        // Appel de la méthode à tester
        double result = metier.calcul();
        
        // Vérification des appels aux mocks
        verify(daoMock1, times(1)).getValue();
        verify(daoMock2, times(1)).getValue();
        
        // Vérification du résultat attendu : (100 * 2) + (42 * 3) = 200 + 126 = 326
        assertEquals(326.0, result, 0.001);
    }
}
