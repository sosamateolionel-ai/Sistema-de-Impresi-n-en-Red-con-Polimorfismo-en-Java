public class ImpresoraLaser extends Impresora {
    private static final int CONSUMO_POR_TRABAJO = 3;

    public ImpresoraLaser(String modelo, int nivelToner) {
        super(modelo, nivelToner);
    }

    @Override
    public boolean imprimirDocumento(String documento) {
        if (!tieneInsumosSuficientes(CONSUMO_POR_TRABAJO)) {
            System.out.printf("[LÁSER - %s] Error: tóner insuficiente (%d%%) para imprimir \"%s\".%n",
                    getModelo(), getNivelTinta(), documento);
            return false;
        }
        consumirTinta(CONSUMO_POR_TRABAJO);
        System.out.printf("[LÁSER - %s] Imprimiendo \"%s\" con tóner monocromático. Tóner restante: %d%%%n",
                getModelo(), documento, getNivelTinta());
        return true;
    }

    @Override
    public String getEstadoOperativo() {
        String estado = tieneInsumosSuficientes(CONSUMO_POR_TRABAJO) ? "LISTA" : "SIN TÓNER";
        return String.format("ImpresoraLaser{modelo='%s', nivelToner=%d%%, estado=%s}",
                getModelo(), getNivelTinta(), estado);
    }
}