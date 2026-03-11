package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")
public class WineStockServiceImplementation implements WineStockService {

    @Override
    public String getMenu() {
        return "Wine Menu:\n"
                + "1 - Cabernet Sauvignon\n"
                + "2 - Merlot\n"
                + "3 - Pinot Noir\n"
                + "4 - Chardonnay\n"
                + "5 - Sauvignon Blanc";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado!";
    }
}