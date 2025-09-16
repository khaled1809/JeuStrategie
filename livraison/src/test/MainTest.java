import org.junit.platform.console.ConsoleLauncher;

public class MainTest {
    public static void main(String[] args) {
        String[] testArgs = {
            "--scan-classpath",
            "--reports-dir=build/test-results" // Dossier où les rapports seront enregistrés
        };

        // Exécuter les tests et capturer le code de sortie
        int exitCode = ConsoleLauncher.execute(System.out, System.err, testArgs)
                                       .getExitCode(); // Récupère le code de sortie

        if (exitCode == 0) {
            System.out.println("Tous les tests sont réussis !");
        } else {
            System.err.println("Certains tests ont échoué. Veuillez corriger les erreurs.");
        }

        // Retourner le code de sortie pour indiquer le succès ou l'échec
        System.exit(exitCode);
    }
}
/* 
javac -cp libs/junit-platform-console-standalone-1.9.3.jar src/test/MainTest.java
java -cp libs/junit-platform-console-standalone-1.9.3.jar:src/test MainTest
 */