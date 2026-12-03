public class ImpresoraMatricial extends Impresora {
    private static final int CONSUMO_POR_TRABAJO = 2;

    public ImpresoraMatricial(String modelo, int nivelCinta) {
        super(modelo, nivelCinta);
    }

    @Override
    public boolean imprimirDocumento(String documento) {
        if (!tieneInsumosSuficientes(CONSUMO_POR_TRABAJO)) {
            System.out.printf("[MATRICIAL - %s] Error: cinta desgastada (%d%%) para \"%s\".%n",
                    getModelo(), getNivelTinta(), documento);
            return false;
        }
        consumirTinta(CONSUMO_POR_TRABAJO);
        System.out.printf("[MATRICIAL - %s] Imprimiendo por impacto \"%s\" (formulario continuo). Cinta: %d%%%n",
                getModelo(), documento, getNivelTinta());
        return true;
    }

    @Override
    public String getEstadoOperativo() {
        String estado = tieneInsumosSuficientes(CONSUMO_POR_TRABAJO) ? "LISTA" : "CAMBIAR CINTA";
        return String.format("ImpresoraMatricial{modelo='%s', nivelCinta=%d%%, estado=%s}",
                getModelo(), getNivelTinta(), estado);
    }
}