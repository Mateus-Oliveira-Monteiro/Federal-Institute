package br.edu.ifsuldeminas.sd.chat.client;

import br.edu.ifsuldeminas.sd.chat.ChatException;
import br.edu.ifsuldeminas.sd.chat.ChatFactory;
import br.edu.ifsuldeminas.sd.chat.MessageContainer;
import br.edu.ifsuldeminas.sd.chat.Sender;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ChatGUI extends JFrame implements MessageContainer {
    
    private JTextField txtLocalPort;
    private JTextField txtRemoteIP;
    private JTextField txtRemotePort;
    private JTextField txtName;
    private JComboBox<String> comboProtocol;
    private JTextArea areaMessages;
    private JTextField txtMessageInput;
    private JButton btnSend;
    private JButton btnConnect;
    
    private Sender sender;
    private String userName;

    public ChatGUI() {
        setTitle("Chat Multicast / UDP / TCP - Sistemas Distribuídos");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Configurações Superiores
        JPanel topPanel = new JPanel(new GridLayout(3, 4, 10, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder("Configurações de Conexão"));
        
        topPanel.add(new JLabel("Seu Nickname:"));
        txtName = new JTextField("Usuario");
        topPanel.add(txtName);
        
        topPanel.add(new JLabel("Protocolo:"));
        comboProtocol = new JComboBox<>(new String[]{"UDP", "TCP", "Multicast"});
        topPanel.add(comboProtocol);
        
        topPanel.add(new JLabel("IP Destino/Grupo:"));
        txtRemoteIP = new JTextField("127.0.0.1");
        topPanel.add(txtRemoteIP);
        
        topPanel.add(new JLabel("Porta Remota/Grupo:"));
        txtRemotePort = new JTextField("1026");
        topPanel.add(txtRemotePort);
        
        topPanel.add(new JLabel("Porta Local (Somente UDP/TCP):"));
        txtLocalPort = new JTextField("1025");
        topPanel.add(txtLocalPort);
        
        // espaços vazios para alinhar
        topPanel.add(new JLabel(""));
        topPanel.add(new JLabel(""));
        topPanel.add(new JLabel(""));
        
        // Atualizar IP Padrão dependendo do protocolo
        comboProtocol.addActionListener(e -> {
            if ("Multicast".equals(comboProtocol.getSelectedItem())) {
                txtLocalPort.setEnabled(false);
                txtRemoteIP.setText("224.0.0.1");
            } else {
                txtLocalPort.setEnabled(true);
                txtRemoteIP.setText("127.0.0.1");
            }
        });
        
        JPanel connectPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnConnect = new JButton("Conectar");
        btnConnect.setFont(new Font("Arial", Font.BOLD, 12));
        connectPanel.add(btnConnect);
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(topPanel, BorderLayout.CENTER);
        headerPanel.add(connectPanel, BorderLayout.SOUTH);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Área de Mensagens
        areaMessages = new JTextArea();
        areaMessages.setEditable(false);
        areaMessages.setLineWrap(true);
        areaMessages.setWrapStyleWord(true);
        areaMessages.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(areaMessages);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Chat"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Envio de Mensagem
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        txtMessageInput = new JTextField();
        txtMessageInput.setEnabled(false);
        txtMessageInput.setFont(new Font("Arial", Font.PLAIN, 14));
        
        btnSend = new JButton("Enviar");
        btnSend.setEnabled(false);
        btnSend.setFont(new Font("Arial", Font.BOLD, 12));
        
        bottomPanel.add(txtMessageInput, BorderLayout.CENTER);
        bottomPanel.add(btnSend, BorderLayout.EAST);
        
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Ações
        btnConnect.addActionListener(e -> conectar());
        
        ActionListener sendAction = e -> enviarMensagem();
        btnSend.addActionListener(sendAction);
        
        txtMessageInput.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_ENTER) {
                    enviarMensagem();
                }
            }
        });
    }
    
    private void conectar() {
        try {
            String protocol = (String) comboProtocol.getSelectedItem();
            userName = txtName.getText().trim();
            
            if (userName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "O nickname não pode ser vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Multicast".equals(protocol)) {
                String groupIP = txtRemoteIP.getText().trim();
                int port = Integer.parseInt(txtRemotePort.getText().trim());
                sender = ChatFactory.buildMulticast(groupIP, port, this);
            } else {
                int localPort = Integer.parseInt(txtLocalPort.getText().trim());
                int remotePort = Integer.parseInt(txtRemotePort.getText().trim());
                String remoteIP = txtRemoteIP.getText().trim();
                boolean isTCP = "TCP".equals(protocol);
                sender = ChatFactory.build(remoteIP, remotePort, localPort, this, isTCP);
            }
            
            areaMessages.append("=== Conectado usando " + protocol + "! ===\n");
            
            // Travar campos de configuração
            txtLocalPort.setEnabled(false);
            txtRemoteIP.setEnabled(false);
            txtRemotePort.setEnabled(false);
            txtName.setEnabled(false);
            comboProtocol.setEnabled(false);
            btnConnect.setEnabled(false);
            
            // Liberar campos de envio
            txtMessageInput.setEnabled(true);
            btnSend.setEnabled(true);
            txtMessageInput.requestFocus();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "As portas devem ser numéricas.", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (ChatException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao iniciar chat: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void enviarMensagem() {
        String msg = txtMessageInput.getText().trim();
        if(!msg.isEmpty() && sender != null) {
            try {
                String protocol = (String) comboProtocol.getSelectedItem();
                if ("Multicast".equals(protocol)) {
                    // Formatação exigida pelo roteiro para Multicast
                    String formattedMessage = "[" + userName + "] " + msg;
                    sender.send(formattedMessage);
                    // Em Multicast o socket recebe o próprio pacote via loopback, então não injetamos na interface.
                } else {
                    String formattedMessage = String.format("%s%s%s", msg, MessageContainer.FROM, userName);
                    sender.send(formattedMessage);
                    areaMessages.append("Você: " + msg + "\n");
                }
                
                txtMessageInput.setText("");
                
            } catch (ChatException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao enviar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void newMessage(String message) {
        if (message == null || message.trim().isEmpty()) return;
        
        SwingUtilities.invokeLater(() -> {
            try {
                if (message.contains(MessageContainer.FROM)) {
                    // Formato antigo UDP/TCP
                    String[] messageParts = message.trim().split(MessageContainer.FROM);
                    if (messageParts.length >= 2) {
                        areaMessages.append(messageParts[1] + ": " + messageParts[0] + "\n");
                    } else {
                        areaMessages.append("Desconhecido: " + message + "\n");
                    }
                } else {
                    // Formato Multicast
                    areaMessages.append(message + "\n");
                }
                areaMessages.setCaretPosition(areaMessages.getDocument().getLength());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new ChatGUI().setVisible(true);
        });
    }
}
