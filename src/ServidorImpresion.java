import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServidorImpresion {
    private final List<Impresora> impresoras = new ArrayList<>();

    public void registrarImpresora(Impresora impresora) {
        if (impresora == null) {
            throw new IllegalArgumentException("La impresora no puede ser nula.");
        }
        impresoras.add(impresora);
    }

    public List<Impresora> getImpresoras() {
        return Collections.unmodifiableList(impresoras);
    }

    public void enviarTrabajoATodas(String documento) {
        System.out.println("\n--- Enviando trabajo a todas las impresoras: \"" + documento + "\" ---");
        for (Impresora impresora : impresoras) {
            impresora.imprimirDocumento(documento);
        }
    }

    public boolean enviarTrabajoA(String modelo, String documento) {
        for (Impresora impresora : impresoras) {
            if (impresora.getModelo().equalsIgnoreCase(modelo)) {
                return impresora.imprimirDocumento(documento);
            }
        }
        System.out.println("No se encontró la impresora con modelo: " + modelo);
        return false;
    }

    public void mostrarEstadoOperativo() {
        System.out.println("\n=== Estado Operativo del Servidor de Impresión ===");
        for (Impresora impresora : impresoras) {
            System.out.println(" - " + impresora.getEstadoOperativo());
        }
    }
}