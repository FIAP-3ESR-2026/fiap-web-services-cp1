package br.com.fiap.winery;

import jakarta.xml.ws.Endpoint;

public class Loader {

    public static void main(String[] args) {

        WineStockServiceImplementation wineStock = new WineStockServiceImplementation();
        String url = "http://localhost:8085/WineStockService";
        System.out.println("Publicando webservices...");
        Endpoint.publish(url, wineStock);
        System.out.println("Serviço publicado!");
    }
}