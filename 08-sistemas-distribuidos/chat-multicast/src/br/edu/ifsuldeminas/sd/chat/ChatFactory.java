package br.edu.ifsuldeminas.sd.chat;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class ChatFactory {
    private static int DEFAULT_RECEIVER_BUFFER_SIZE = 1000;
    private static String serverName;
    private static int serverPort;
    private static int localPort;
    private static MessageContainer container;

    public static Sender build(String serverName, int serverPort, int localPort, MessageContainer container) throws ChatException {
        return build(serverName, serverPort, localPort, container, false);
    }
    
    public static Sender build(String serverName, int serverPort, int localPort, MessageContainer container, boolean isTCP) throws ChatException {
        ChatFactory.serverName = serverName;
        ChatFactory.serverPort = serverPort;
        ChatFactory.localPort = localPort;
        ChatFactory.container = container;
        
        if (isTCP) {
            new TCPReceiver(ChatFactory.localPort, ChatFactory.container);
            return new TCPSender(ChatFactory.serverName, ChatFactory.serverPort);
        } else {
            try {
                new UDPReceiver(ChatFactory.localPort, DEFAULT_RECEIVER_BUFFER_SIZE, ChatFactory.container);
                return new UDPSender(InetAddress.getByName(ChatFactory.serverName), ChatFactory.serverPort);
            } catch (UnknownHostException unknownHostException) {
                throw new ChatException("Servidor não conhecido.", unknownHostException);
            }
        }
    }

    public static Sender buildMulticast(String groupIP, int port, MessageContainer container) throws ChatException {
        new MulticastReceiver(groupIP, port, container);
        return new MulticastSender(groupIP, port);
    }
}
