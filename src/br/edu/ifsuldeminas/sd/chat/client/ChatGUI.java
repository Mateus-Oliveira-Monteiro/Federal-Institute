package br.edu.ifsuldeminas.sd.chat.client;

import br.edu.ifsuldeminas.sd.chat.ChatException;
import br.edu.ifsuldeminas.sd.chat.ChatFactory;
import br.edu.ifsuldeminas.sd.chat.MessageContainer;
import br.edu.ifsuldeminas.sd.chat.Sender;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import javax.imageio.ImageIO;

public class ChatGUI extends JFrame implements MessageContainer {

    // Cores do WhatsApp
    private static final Color WHATSAPP_GREEN = new Color(37, 211, 102);
    private static final Color WHATSAPP_DARK_GREEN = new Color(7, 94, 84);
    private static final Color WHATSAPP_LIGHT_GREEN = new Color(220, 248, 198);
    private static final Color WHATSAPP_BACKGROUND = new Color(236, 229, 221);
    private static final Color WHATSAPP_WHITE = Color.WHITE;

    private JTextField txtLocalPort;
    private JTextField txtRemoteIP;
    private JTextField txtRemotePort;
    private JTextField txtName;
    private JCheckBox chkTCP;
    private JTextPane areaMessages;
    private JTextField txtMessageInput;
    private JButton btnSend;
    private JButton btnConnect;
    private StyledDocument doc;

    private Sender sender;
    private String userName;

    public ChatGUI() {
        setTitle("ZapZap - Chat UDP/TCP");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(WHATSAPP_BACKGROUND);
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(0, 0));

        // Configurações Superiores
        JPanel topPanel = new JPanel(new GridLayout(3, 4, 10, 5));
        topPanel.setBackground(WHATSAPP_DARK_GREEN);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, WHATSAPP_GREEN),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblName = new JLabel("Seu Nome:");
        lblName.setForeground(Color.WHITE);
        topPanel.add(lblName);
        txtName = new JTextField("Usuario");
        styleTextField(txtName);
        topPanel.add(txtName);

        JLabel lblLocalPort = new JLabel("Porta Local (Receber):");
        lblLocalPort.setForeground(Color.WHITE);
        topPanel.add(lblLocalPort);
        txtLocalPort = new JTextField("1025");
        styleTextField(txtLocalPort);
        topPanel.add(txtLocalPort);

        JLabel lblRemoteIP = new JLabel("IP Remoto (Destino):");
        lblRemoteIP.setForeground(Color.WHITE);
        topPanel.add(lblRemoteIP);
        txtRemoteIP = new JTextField("127.0.0.1");
        styleTextField(txtRemoteIP);
        topPanel.add(txtRemoteIP);

        JLabel lblRemotePort = new JLabel("Porta Remota (Destino):");
        lblRemotePort.setForeground(Color.WHITE);
        topPanel.add(lblRemotePort);
        txtRemotePort = new JTextField("1026");
        styleTextField(txtRemotePort);
        topPanel.add(txtRemotePort);

        JLabel lblProtocol = new JLabel("Protocolo:");
        lblProtocol.setForeground(Color.WHITE);
        topPanel.add(lblProtocol);
        chkTCP = new JCheckBox("Usar TCP (Orientado a conexão)");
        chkTCP.setForeground(Color.WHITE);
        chkTCP.setBackground(WHATSAPP_DARK_GREEN);
        topPanel.add(chkTCP);

        topPanel.add(new JLabel(""));
        topPanel.add(new JLabel(""));

        JPanel connectPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        connectPanel.setBackground(WHATSAPP_DARK_GREEN);
        btnConnect = new JButton("Conectar");
        styleButton(btnConnect, WHATSAPP_GREEN);
        connectPanel.add(btnConnect);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(WHATSAPP_DARK_GREEN);
        headerPanel.add(topPanel, BorderLayout.CENTER);
        headerPanel.add(connectPanel, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);
        
        // Área de Mensagens com fundo do WhatsApp
        areaMessages = new JTextPane() {
            private Image backgroundImage;

            {
                try {
                    backgroundImage = ImageIO.read(new File("src/br/edu/ifsuldeminas/sd/chat/client/assets/WhatsApp_icon.png"));
                } catch (Exception e) {
                    backgroundImage = null;
                }
            }

            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(WHATSAPP_BACKGROUND);
                g.fillRect(0, 0, getWidth(), getHeight());

                if (backgroundImage != null) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.05f));
                    int imgWidth = 200;
                    int imgHeight = 200;
                    int x = (getWidth() - imgWidth) / 2;
                    int y = (getHeight() - imgHeight) / 2;
                    g2d.drawImage(backgroundImage, x, y, imgWidth, imgHeight, this);
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
                }

                super.paintComponent(g);
            }
        };

        areaMessages.setEditable(false);
        areaMessages.setOpaque(false);
        areaMessages.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        doc = areaMessages.getStyledDocument();

        JScrollPane scrollPane = new JScrollPane(areaMessages);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(WHATSAPP_BACKGROUND);
        add(scrollPane, BorderLayout.CENTER);
        
        // Envio de Mensagem
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(WHATSAPP_BACKGROUND);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(2, 0, 0, 0, WHATSAPP_DARK_GREEN),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        txtMessageInput = new JTextField();
        txtMessageInput.setEnabled(false);
        txtMessageInput.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtMessageInput.setBackground(Color.WHITE);
        txtMessageInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WHATSAPP_DARK_GREEN, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        btnSend = new JButton("Enviar");
        btnSend.setEnabled(false);
        styleButton(btnSend, WHATSAPP_GREEN);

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
            int localPort = Integer.parseInt(txtLocalPort.getText().trim());
            int remotePort = Integer.parseInt(txtRemotePort.getText().trim());
            String remoteIP = txtRemoteIP.getText().trim();
            boolean isTCP = chkTCP.isSelected();
            userName = txtName.getText().trim();
            
            if (userName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "O nome não pode ser vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            sender = ChatFactory.build(remoteIP, remotePort, localPort, this, isTCP);
            
            String protocolo = isTCP ? "TCP" : "UDP";
            appendSystemMessage("Conectado usando " + protocolo + "!");
            
            // Travar campos de configuração
            txtLocalPort.setEnabled(false);
            txtRemoteIP.setEnabled(false);
            txtRemotePort.setEnabled(false);
            txtName.setEnabled(false);
            chkTCP.setEnabled(false);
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
                String formattedMessage = String.format("%s%s%s", msg, MessageContainer.FROM, userName);
                sender.send(formattedMessage);

                appendSentMessage(msg);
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
                String[] messageParts = message.trim().split(MessageContainer.FROM);
                if (messageParts.length >= 2) {
                    appendReceivedMessage(messageParts[0], messageParts[1]);
                } else {
                    appendReceivedMessage(message, "Desconhecido");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textField.setBackground(Color.WHITE);
        textField.setForeground(Color.BLACK);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WHATSAPP_GREEN, 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }

    private void appendSentMessage(String message) {
        try {
            Style style = doc.addStyle("SentMessage", null);
            StyleConstants.setForeground(style, Color.BLACK);
            StyleConstants.setBackground(style, WHATSAPP_LIGHT_GREEN);
            StyleConstants.setFontFamily(style, "Segoe UI");
            StyleConstants.setFontSize(style, 14);

            doc.insertString(doc.getLength(), "  Você: " + message + "  \n", style);
            doc.insertString(doc.getLength(), "\n", null);
            areaMessages.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    private void appendReceivedMessage(String message, String sender) {
        try {
            Style style = doc.addStyle("ReceivedMessage", null);
            StyleConstants.setForeground(style, Color.BLACK);
            StyleConstants.setBackground(style, WHATSAPP_WHITE);
            StyleConstants.setFontFamily(style, "Segoe UI");
            StyleConstants.setFontSize(style, 14);

            doc.insertString(doc.getLength(), "  " + sender + ": " + message + "  \n", style);
            doc.insertString(doc.getLength(), "\n", null);
            areaMessages.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    private void appendSystemMessage(String message) {
        try {
            Style style = doc.addStyle("SystemMessage", null);
            StyleConstants.setForeground(style, Color.WHITE);
            StyleConstants.setBackground(style, WHATSAPP_DARK_GREEN);
            StyleConstants.setFontFamily(style, "Segoe UI");
            StyleConstants.setFontSize(style, 13);
            StyleConstants.setBold(style, true);
            StyleConstants.setAlignment(style, StyleConstants.ALIGN_CENTER);

            doc.insertString(doc.getLength(), "  ★ " + message + " ★  \n", style);
            doc.insertString(doc.getLength(), "\n", null);
            areaMessages.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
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
