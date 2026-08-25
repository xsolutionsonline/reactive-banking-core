import java.util.function.Supplier;

public class SecurityManager {

    // Simula una operación costosa: Conectar a un HSM o leer un certificado del disco
    private String loadHeavyCertificate() {
        System.out.println(">>> Operación Costosa: Cargando certificado desde bóveda segura...");
        return "CERT_V1_2024_RSA_4096";
    }

    public void processTransaction(boolean needsSignature, Supplier<String> certSupplier) {
        if (needsSignature) {
            // El certificado SOLO se carga aquí. 
            // Si needsSignature es false, jamás se ejecuta loadHeavyCertificate()
            String cert = certSupplier.get();
            System.out.println("Firmando transacción con: " + cert);
        } else {
            System.out.println("Transacción estándar: No requiere firma.");
        }
    }

    public static void main(String[] args) {
        SecurityManager manager = new SecurityManager();

        // Pasamos el comportamiento (Supplier), no el valor ya calculado
        Supplier<String> vaultSupplier = () -> manager.loadHeavyCertificate();

        System.out.println("--- Inicio del flujo ---");
        manager.processTransaction(false, vaultSupplier); // No imprime "Operación Costosa"
        manager.processTransaction(true, vaultSupplier);  // SÍ imprime "Operación Costosa"
    }
}
