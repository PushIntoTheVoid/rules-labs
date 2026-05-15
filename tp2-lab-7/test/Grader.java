import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

public class Grader {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   SISTEMA DE CALIFICACIÓN AUTOMÁTICA   ");
        System.out.println("==========================================");
        
        double totalScore = 0;
        
        totalScore += runTestClass(TextFieldTest.class, 20.0, "TextField (Componente)");
        totalScore += runTestClass(ButtonTest.class, 20.0, "Button (Componente)");
        totalScore += runTestClass(LoginPanelTest.class, 40.0, "LoginPanel (Interfaz)");
        totalScore += runTestClass(MainWindowTest.class, 20.0, "MainWindow (Ventana)");
        
        System.out.println("==========================================");
        System.out.printf(" NOTA FINAL: %.2f / 100.00\n", totalScore);
        System.out.println("==========================================");
        
        if (totalScore == 100.0) {
            System.out.println("¡Excelente trabajo! Todos los requisitos cumplidos.");
        } else if (totalScore >= 51.0) {
            System.out.println("Aprobado. Revisa los fallos para mejorar.");
        } else {
            System.out.println("Reprobado. Necesitas corregir la implementación.");
        }
    }

    private static double runTestClass(Class<?> testClass, double maxPoints, String label) {
        SummaryGeneratingListener listener = new SummaryGeneratingListener();
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(selectClass(testClass))
                .build();
        Launcher launcher = LauncherFactory.create();
        launcher.registerTestExecutionListeners(listener);
        launcher.execute(request);
        
        TestExecutionSummary summary = listener.getSummary();
        long succeeded = summary.getTestsSucceededCount();
        long total = summary.getTestsFoundCount();
        
        double classScore = (total == 0) ? 0 : (double) succeeded / total * maxPoints;
        
        System.out.printf("%-25s | Tests: %d/%d | Puntos: %.2f/%.2f\n", 
            label, succeeded, total, classScore, maxPoints);
            
        return classScore;
    }
}
