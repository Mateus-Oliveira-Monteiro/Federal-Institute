package br.edu.ifsuldeminas.sd.chat;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

class MulticastReceiver implements Receiver {
    private static int MIN_BUFFER_SIZE = 1000;
    private int portNumber;
    private String groupIP;
    private MessageContainer container;
    private boolean isRunning = false;
    private MulticastSocket receiverSocket;
    private InetAddress groupAddress;

    public MulticastReceiver(String groupIP, int portNumber, MessageContainer container) throws ChatException {
        this.groupIP = groupIP;
        this.portNumber = portNumber;
        this.container = container;
        try {
            this.groupAddress = InetAddress.getByName(groupIP);
            this.receiverSocket = new MulticastSocket(portNumber);
            this.receiverSocket.joinGroup(groupAddress);
        } catch (IOException e) {
            throw new ChatException("Erro ao iniciar MulticastReceiver.", e);
        }
        new Thread(this).start();
    }

    @Override
    public void run() {
        if (!isRunning) {
            isRunning = true;
            while (true) {
                try {
                    byte[] incomingBuffer = new byte[MIN_BUFFER_SIZE];
                    DatagramPacket received = new DatagramPacket(incomingBuffer, incomingBuffer.length);
                    receiverSocket.receive(received);
                    
                    String message = new String(received.getData(), 0, received.getLength());
                    container.newMessage(message);
                } catch (IOException e) {
                    container.newMessage("Erro ao receber mensagem multicast.");
                }
            }
        }
    }
}
