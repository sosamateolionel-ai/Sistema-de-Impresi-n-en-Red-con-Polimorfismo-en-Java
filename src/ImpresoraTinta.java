public class ImpresoraTinta extends Impresora {
    private static final int CONSUMO_POR_TRABAJO = 8;
    private static final int NIVEL_MINIMO_CABEZAL = 5;

    public ImpresoraTinta(String modelo, int nivelTinta) {
        super(modelo, nivelTinta);
    }

    @Override
    public boolean imprimirDocumento(String documento) {
        if (nivelTinta < NIVEL_MINIMO_CABEZAL || !tieneInsumosSuficientes(CONSUMO_POR_TRABAJO)) {
            System.out.printf("[TINTA - %s] Error: nivel de tinta crítico (%d%%) para \"%s\".%n",
                    getModelo(), getNivelTinta(), documento);
            return false;
        }
        consumirTinta(CONSUMO_POR_TRABAJO);
        System.out.printf("[TINTA - %s] Imprimiendo a color \"%s\". Tinta restante: %d%%%n",
                getModelo(), documento, getNivelTinta());
        return true;
    }

    @Override
    public String getEstadoOperativo() {
        boolean operativa = nivelTinta >= NIVEL_MINIMO_CABEZAL && tieneInsumosSuficientes(CONSUMO_POR_TRABAJO);
        String estado = operativa ? "LISTA" : "RECARGAR TINTA";
        return String.format("ImpresoraTinta{modelo='%s', nivelTinta=%d%%, estado=%s}",
                getModelo(), getNivelTinta(), estado);
    }
}