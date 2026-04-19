package src.UDP;

import UDP.Product;
import javafx.util.Pair;
import src.ClientUtils;

public class BbhDOu5kV {
    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2209);
        ClientUtils utils = new ClientUtils();

        UdpServer.SendData(";B21DCCN451;bhDOu5kV");
        Pair<byte[], Product> respone = UdpServer.<Product>ReceiveObject();
        byte[] requestId = respone.getKey();
        Product product = respone.getValue();
        
        String newProName = utils.fixName(product.getName());
        int newProQuantity = utils.fixQuantity(product.getQuantity());
        product.setName(newProName);
        product.setQuantity(newProQuantity);
        System.out.println(product);
        UdpServer.<Product>SendObject(requestId, product);
        UdpServer.Close();
    }
}
