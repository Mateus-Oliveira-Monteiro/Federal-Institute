package br.edu.ifsuldeminas.sd.chat;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

class MulticastSender implements Sender {
    private MulticastSocket senderSocket;
    private InetAddress groupAddress;
    private int port;

    public MulticastSender(String groupIP, int port) throws ChatException {
        try {
            this.groupAddress = InetAddress.getByName(groupIP);
            this.port = port;
            this.senderSocket = new MulticastSocket();
        } catch (IOException e) {
            throw new ChatException("Erro ao iniciar MulticastSender.", e);
        }
    }

    @Override
    public void send(String message) throws ChatException {
        try {
            byte[] messageBytes = message.getBytes();
            DatagramPacket packet = new DatagramPacket(messageBytes, messageBytes.length, groupAddress, port);
            senderSocket.send(packet);
        } catch (IOException e) {
            throw new ChatException("Sua mensagem não foi enviada.", e);
        }
    }
}
