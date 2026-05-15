package padroescomportamentais.memento;

public class PedidoEstadoPendente implements PedidoEstado {

    private PedidoEstadoPendente() {}
    private static PedidoEstadoPendente instance = new PedidoEstadoPendente();
    public static PedidoEstadoPendente getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Pendente";
    }

}
