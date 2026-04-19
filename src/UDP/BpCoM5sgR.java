package src.UDP;

import java.util.HashSet;

import src.ClientUtils;

public class BpCoM5sgR {
    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2207);
        UdpServer.SendData(";B21DCCN451;pCoM5sgR");
        String respone = UdpServer.ReceiveData();
        System.out.println(respone);

        ClientUtils utils = new ClientUtils();
        String[] result = utils.slideStringBySemi(respone);

        String str1 = result[1];
        String str2 = result[2];

        HashSet<Character> set1 = new HashSet<>();
        for (char c : str2.toCharArray()) {
            set1.add(c);
        }

        String message = "";
        for (char c : str1.toCharArray()) {
            if (!set1.contains(c)) {
                message += c;
            }
        }
        System.out.println(message);
        UdpServer.SendData(message);

        UdpServer.Close();
    }
}
