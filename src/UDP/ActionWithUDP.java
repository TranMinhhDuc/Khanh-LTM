package src.UDP;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

import javafx.util.Pair;

class ActionWithUDP {
    private static final String IP = "ptit.store";
    private InetAddress address;
    private DatagramSocket socket;
    private int port;

    ActionWithUDP(int port) {
        this.port = port;
        InitUdpServer();
    }
    
    private void InitUdpServer() {
        try {
            this.socket = new DatagramSocket();
            this.address = InetAddress.getByName(IP);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void SendData(String data) {
        try {
            byte[] buffer = data.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, this.port);
            socket.send(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String ReceiveData() {
        try {
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            return new String(packet.getData(), 0, packet.getLength());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <T> Pair<byte[], T> ReceiveObject() {
        try {
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            byte[] data = packet.getData();
            byte[] requestId = new byte[8];
            System.arraycopy(data, 0, requestId, 0, 8);

            ByteArrayInputStream bais = new ByteArrayInputStream(data, 8, packet.getLength() - 8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            T product = (T) ois.readObject();
            return new Pair<>(requestId, product);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <T> void SendObject(byte[] requestId, T object) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(object);
            oos.flush();

            byte[] objectByte = baos.toByteArray();
            
            byte[] sendBack = new byte[8 + objectByte.length];
            System.arraycopy(requestId, 0, sendBack, 0, 8);
            System.arraycopy(objectByte, 0, sendBack, 8, objectByte.length);
            DatagramPacket packet = new DatagramPacket(sendBack, sendBack.length, address, this.port);
            socket.send(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void Close() {
        socket.close();
    }
}