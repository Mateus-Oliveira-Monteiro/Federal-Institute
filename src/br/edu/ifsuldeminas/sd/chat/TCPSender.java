package br.edu.ifsuldeminas.sd.chat;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

class TCPSender implements Sender {
    private String receiver;
    private int receiverPort;
    private Socket socket;
    private PrintWriter out;

    public TCPSender(String receiver, int receiverPort) {
        this.receiver = receiver;
        this.receiverPort = receiverPort;
    }

    public void send(String message) throws ChatException {
        try {
            if (socket == null || socket.isClosed() || (out != null && out.checkError())) {
                if (socket != null && !socket.isClosed()) {
                    try { socket.close(); } catch (IOException ignore) {}
                }
                socket = new Socket(receiver, receiverPort);
                out = new PrintWriter(socket.getOutputStream(), true);
            }
            
            out.println(message);
            
            if (out.checkError()) {
                throw new ChatException(String.format("Sua mensagem '%s' não foi enviada.", message), new IOException("Erro ao escrever no socket"));
            }
        } catch (IOException e) {
            throw new ChatException(String.format("Sua mensagem '%s' não foi enviada.", message), e);
        }
    }
}
