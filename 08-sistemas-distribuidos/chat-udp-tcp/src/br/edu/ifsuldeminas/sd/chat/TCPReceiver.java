package br.edu.ifsuldeminas.sd.chat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

class TCPReceiver implements Receiver {
    private int portNumber;
    private MessageContainer container;
    private boolean isRunning = false;
    private ServerSocket serverSocket;

    public TCPReceiver(int portNumber, MessageContainer container) throws ChatException {
        this.portNumber = portNumber;
        this.container = container;
        try {
            this.serverSocket = new ServerSocket(portNumber);
        } catch (IOException e) {
            throw new ChatException("Houve algum erro ao iniciar o receiver TCP.", e);
        }
        new Thread(this).start();
    }

    public void run() {
        if (!isRunning) {
            isRunning = true;
            while (true) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    new Thread(() -> {
                        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                            String message;
                            while ((message = in.readLine()) != null) {
                                container.newMessage(message);
                            }
                        } catch (IOException e) {
                            // Conexão encerrada ou erro de leitura
                        }
                    }).start();
                } catch (IOException e) {
                    container.newMessage("Houve algum erro ao receber conexão TCP.");
                }
            }
        }
    }
}
