package src.UDP;

import java.util.HashSet;

import src.ClientUtils;

public class BGFRLWMZn {
    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2208);
        UdpServer.SendData(";B21DCCN451;GFRLWMZn");
        String respone = UdpServer.ReceiveData();
        System.out.println(respone);
        ClientUtils utils = new ClientUtils();
        String[] result = utils.slideStringBySemi(respone);
        String str1 = result[0];
        String str2 = result[1];
        System.out.println("input: " + str2);

        HashSet<Character> set = new HashSet<>();
        String data = "";
        for(char c : str2.toCharArray()) {
            if(((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) && !set.contains(c)) {
                set.add(c);
                data += c;
            }
        }
        System.out.println("output: " + data);
        UdpServer.SendData(str1 + ";" + data);
        UdpServer.Close();
    }
}
