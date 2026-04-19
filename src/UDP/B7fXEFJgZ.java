package src.UDP;

import src.ClientUtils;
public class B7fXEFJgZ {
    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2207);
        UdpServer.SendData(";B21DCCN451;7fXEFJgZ");
        String respone = UdpServer.ReceiveData();
        System.out.println(respone);

        ClientUtils utils = new ClientUtils();
        String[] result = utils.slideStringBySemi(respone);
        String str = result[1];
        Integer s = Integer.valueOf(result[2]);
        
        String message = "";
        for (char c : str.toCharArray()) {
            message += (char)((c - 'A' + s) % 26 + 'A');
        }
        UdpServer.SendData(message);
        System.out.println(message);
    }
}
