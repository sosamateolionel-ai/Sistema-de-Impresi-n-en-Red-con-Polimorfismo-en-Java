public class SistemaImpresionRed {
    public static void main(String[] args) {
        ServidorImpresion servidor = new ServidorImpresion();

        servidor.registrarImpresora(new ImpresoraLaser("HP LaserJet Pro M404", 12));
        servidor.registrarImpresora(new ImpresoraTinta("Epson EcoTank L3250", 10));
        servidor.registrarImpresora(new ImpresoraMatricial("Epson LX-350", 3));

        servidor.mostrarEstadoOperativo();

        servidor.enviarTrabajoATodas("Reporte_Mensual_Finanzas.pdf");
        servidor.enviarTrabajoATodas("Factura_0001-00004821.txt");

        servidor.mostrarEstadoOperativo();
    }
}