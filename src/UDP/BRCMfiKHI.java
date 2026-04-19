package src.UDP;

import java.util.TreeSet;

import src.ClientUtils;

public class BRCMfiKHI {
    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2207);
        UdpServer.SendData(";B21DCCN451;RCMfiKHI");
        String respone = UdpServer.ReceiveData();
        System.out.println(respone);
        ClientUtils utils = new ClientUtils();
        String[] result = utils.slideStringBySemi(respone);
        String requestId = result[0];
        Integer maxNum = Integer.parseInt(result[1]);
        String str2 = result[2];
        
        String[] nums = utils.slideStringByComma(str2);
        TreeSet<Integer> numSet = new TreeSet<>();
        for(String num : nums) {
            numSet.add(Integer.parseInt(num));
        }
        
        String data = "";
        Integer cnt = 1;
        for(Integer num : numSet) {
            while (cnt != num) {
                data += cnt.toString() + ",";
                cnt++;
            }
            cnt = num + 1;
        }
        while (cnt <= maxNum) {
            data += cnt.toString() + ",";
            cnt++;
        }
        data = data.substring(0, data.length() - 1);
        System.out.println(data);
        UdpServer.SendData(requestId + ";" + data);
        UdpServer.Close();
    }
}
