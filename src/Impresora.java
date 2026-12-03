public abstract class Impresora {
    private final String modelo;
    protected int nivelTinta; // Porcentaje de 0 a 100

    protected Impresora(String modelo, int nivelTinta) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo de la impresora no puede estar vacío.");
        }
        this.modelo = modelo;
        this.nivelTinta = Math.max(0, Math.min(100, nivelTinta));
    }

    public String getModelo() {
        return modelo;
    }

    public int getNivelTinta() {
        return nivelTinta;
    }

    public boolean tieneInsumosSuficientes(int consumoRequerido) {
        return nivelTinta >= consumoRequerido;
    }

    protected void consumirTinta(int cantidad) {
        nivelTinta = Math.max(0, nivelTinta - cantidad);
    }

    public abstract boolean imprimirDocumento(String documento);

    public abstract String getEstadoOperativo();
}