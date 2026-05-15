import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.engine.TestExecutionResult;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

import java.util.HashSet;
import java.util.Set;

public class Grader {
    public static void main(String[] args) {
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(
                        selectClass(InterfaceTest.class),
                        selectClass(ElectronicTest.class),
                        selectClass(StoreTest.class),
                        selectClass(AccessoryTest.class)
                )
                .build();

        Launcher launcher = LauncherFactory.create();
        
        GradingListener listener = new GradingListener();
        launcher.registerTestExecutionListeners(listener);
        launcher.execute(request);

        listener.printReport();
    }

    private static class GradingListener implements TestExecutionListener {
        private int part1Passed = 0;
        private int part1Total = 8;
        private int part2Passed = 0;
        private int part2Total = 4;
        
        private Set<String> part1Tests = new HashSet<>();
        private Set<String> part2Tests = new HashSet<>();

        public GradingListener() {
            // Part 1 Tests
            part1Tests.add("testProductIsInterface");
            part1Tests.add("testProductHasMethods");
            part1Tests.add("testDiscountableIsFunctionalInterface");
            part1Tests.add("testDiscountableHasMethod");
            part1Tests.add("testElectronicImplementsProduct");
            part1Tests.add("testElectronicGetters");
            part1Tests.add("testStoreAddProduct");
            part1Tests.add("testStoreApplyDiscount");

            // Part 2 Tests
            part2Tests.add("testAccessoryImplementsProduct");
            part2Tests.add("testAccessoryGetters");
            part2Tests.add("testStoreComplexDiscounts");
            part2Tests.add("testStoreCombinedDiscounts");
        }

        @Override
        public void executionFinished(TestIdentifier testIdentifier, TestExecutionResult testExecutionResult) {
            if (testIdentifier.isTest()) {
                String testName = testIdentifier.getDisplayName().replace("()", "");
                boolean passed = testExecutionResult.getStatus() == TestExecutionResult.Status.SUCCESSFUL;

                if (passed) {
                    if (part1Tests.contains(testName)) {
                        part1Passed++;
                    } else if (part2Tests.contains(testName)) {
                        part2Passed++;
                    }
                }
            }
        }

        public void printReport() {
            double part1Score = part1Passed * 7.5;
            double part2Score = part2Passed * 10.0;
            double totalScore = part1Score + part2Score;

            System.out.println("\n========================================");
            System.out.println("      REPORTE DE CALIFICACION");
            System.out.println("========================================");
            System.out.println(String.format("Parte 1 (Estructura Base): %d/%d tests pasados", part1Passed, part1Total));
            System.out.println(String.format("Puntaje Parte 1: %.2f / 60.00", part1Score));
            System.out.println("----------------------------------------");
            System.out.println(String.format("Parte 2 (Avanzado): %d/%d tests pasados", part2Passed, part2Total));
            System.out.println(String.format("Puntaje Parte 2: %.2f / 40.00", part2Score));
            System.out.println("========================================");
            System.out.println(String.format("NOTA FINAL: %.2f / 100.00", totalScore));
            System.out.println("========================================\n");
        }
    }
}
