package br.com.fiap.winery;
import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")
public class WineStockServiceImplementation implements WineStockService{

    public WineStockServiceImplementation(){
    }

    @Override
    public String getMenu() {
        return "=== Catálogo de Vinhos por Uva ===\n" +
                "1. Cabernet Sauvignon - R$ 85,00\n" +
                "2. Chardonnay - R$ 60,00\n";
    };

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado! Você solicitou " + quantity + " garrafa(s) do vinho " + name + ".";
    };

}
