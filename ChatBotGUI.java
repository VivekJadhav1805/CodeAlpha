import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ChatBotGUI extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    // Predefined FAQ responses
    private Map<String, String> knowledgeBase;

    public ChatBotGUI() {
        setTitle(" AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field + button
        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        // Knowledge base (FAQ-like responses)
        knowledgeBase = new HashMap<>();
        knowledgeBase.put("hello", "Hello!  How can I assist you today?");
        knowledgeBase.put("hi", "Hi there!  How are you?");
        knowledgeBase.put("how are you", "I'm just code, but I'm doing great! Thanks for asking.");
        knowledgeBase.put("what is your name", "I'm your AI ChatBot built in Java.");
        knowledgeBase.put("bye", "Goodbye!  Have a great day.");
        knowledgeBase.put("thanks", "You're welcome! ");
        knowledgeBase.put("java", "Java is a popular object-oriented programming language.");
        knowledgeBase.put("help", "You can ask me about Java, greetings, or say 'bye' to exit.");

        // Button action
        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
    }

    private void sendMessage() {
        String userText = inputField.getText().trim().toLowerCase();
        if (userText.isEmpty()) return;

        // Show user input
        chatArea.append("You: " + userText + "\n");
        inputField.setText("");

        // Generate response
        String response = getResponse(userText);
        chatArea.append("Bot: " + response + "\n\n");
    }

    private String getResponse(String input) {
        // Rule-based matching
        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        return "I'm not sure how to respond . Try asking about Java, greetings, or 'help'.";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatBotGUI().setVisible(true));
    }
}
