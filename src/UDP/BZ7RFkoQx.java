package src.UDP;

import src.ClientUtils;

public class BZ7RFkoQx {

    public static void main(String[] args) {
        ActionWithUDP UdpServer = new ActionWithUDP(2207);
        UdpServer.SendData(";B21DCCN451;Z7RFkoQx");
        String respone = UdpServer.ReceiveData();
        System.out.println(respone);
        ClientUtils utils = new ClientUtils();
        String[] result = utils.slideStringBySemi(respone);
        String requestId = result[0];
        Integer maxNum = Integer.parseInt(result[1]);
        String str2 = result[2];
        
        String[] nums = utils.slideStringByComma(str2);
        
        
        Integer cnt = 1;
        String message = "";
        for(int j = 0; j < nums.length; j++) {
            Integer currentNum = Integer.parseInt(nums[j]);
            System.out.println("currentNum: " + currentNum);
            while (cnt != currentNum) {
                message += cnt.toString() + ",";
                System.out.println("message: " + message);
                cnt ++;
            }
            cnt = currentNum + 1;
        }

        while (cnt <= maxNum) {
            message += cnt.toString() + ",";
            cnt ++;
        }

        String data = requestId + ";" + message.substring(0, message.length() - 1);
        System.out.println(data);
        UdpServer.SendData(data);
        UdpServer.Close();
    }
}