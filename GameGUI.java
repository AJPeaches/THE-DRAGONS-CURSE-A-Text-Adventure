package TextAdventure;

import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class GameGUI {
    // UI Components
    private JFrame window;
    private JTextArea roomDescArea, outputArea;
    private JTextField inputField;
    private JLabel RoomLabel;
    private JButton InventoryButton;
    //Color variables
    private Color backgroundColor = new Color(173, 121, 92); //light brown
    private Color textColor = new Color(80, 48, 48); // Dark Brown Color
    private Color panelColor = new Color(218, 190, 140); //Sandy brown color
    private Color labelColor = new Color(113, 72, 65); //second darkest brown color
    //Gameplay Variables
    public Room location = Game.getLocation();

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new GameGUI().createGUI());
    }

    public void createGUI(){
        window = new JFrame("Dragon's Curse: Explore the Temple! - Text Adventure");
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(backgroundColor);
        ((JComponent) window.getContentPane()).setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50)); // Add a border to the window
        window.setLayout(new BorderLayout(50, 50)); // Custom absolute layout for retro precision

        // 2. Setup the Top/Player Stats Bar
        JPanel statsPanel = new JPanel();
        //statsPanel.setBounds(50, 20, 700, 40);
        statsPanel.setBackground(panelColor);
        statsPanel.setLayout(new GridLayout(1, 2));

        RoomLabel = new JLabel("Location: " + location.getName());
        RoomLabel.setForeground(labelColor);
        RoomLabel.setFont(new Font("Courier New", Font.PLAIN, 20));

        InventoryButton = new JButton("Inventory");
        InventoryButton.setBackground(backgroundColor);
        InventoryButton.setForeground(labelColor);
        InventoryButton.setBorder(BorderFactory.createLineBorder(labelColor, 1));
        InventoryButton.setFont(new Font("Courier New", Font.PLAIN, 20));
        InventoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Handle inventory button click
                outputArea.append(Game.getInventory());
            }
        });
        statsPanel.add(InventoryButton);
        statsPanel.add(RoomLabel);
        statsPanel.setBorder(BorderFactory.createLineBorder(labelColor, 3));

        window.add(statsPanel, BorderLayout.NORTH);
        
        //input area
        inputField = new JTextField();
        //inputField.setBounds(50, 360, 700, 40);
        inputField.setBackground(panelColor);
        inputField.setForeground(textColor);
        inputField.setFont(new Font("Courier New", Font.PLAIN, 22));
        inputField.setBorder(BorderFactory.createLineBorder(labelColor, 3));
        inputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = inputField.getText();
                if (!command.trim().isEmpty())
                    Game.runGame(command);
                inputField.setText("");
            }
        });

        window.add(inputField, BorderLayout.SOUTH);

        // 3. Setup the Main Text Story Area
        JPanel outputPanel = new JPanel();
       //outputPanel.setBounds(50, 90, 700, 250);
        outputPanel.setBackground(panelColor);
        outputPanel.setBorder(BorderFactory.createLineBorder(labelColor, 3));
        
        roomDescArea = new JTextArea();
        //roomDescArea.setBounds(50, 90, 700, 250);
        roomDescArea.setBackground(panelColor);
        roomDescArea.setForeground(textColor);
        roomDescArea.setFont(new Font("Courier New", Font.PLAIN, 22));
        roomDescArea.setLineWrap(true);
        roomDescArea.setWrapStyleWord(true);
        roomDescArea.setEditable(false);
        roomDescArea.setBorder(BorderFactory.createLineBorder(labelColor, 3));
        
        outputPanel.setLayout(new GridLayout(2,1));

        JScrollPane roomscroll = new JScrollPane(roomDescArea);
        roomscroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        roomscroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        outputPanel.add(roomscroll);
        
        //outputPanel.add(roomDescArea);

        outputArea = new JTextArea();
        //outputArea.setBounds(50, 90, 700, 500);
        outputArea.setBackground(panelColor);
        outputArea.setForeground(textColor);
        outputArea.setFont(new Font("Courier New", Font.PLAIN, 22));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createLineBorder(labelColor, 3));

        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        outputPanel.add(scroll);

        //outputPanel.add(outputArea, BorderLayout.SOUTH);
        
        window.add(outputPanel, BorderLayout.CENTER);

        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
    
    public void updateGameText(String text) {
        outputArea.setText(""); // Clear previous output
        roomDescArea.setText(""); // Clear previous room description
        RoomLabel.setText("Location: " + Game.getLocation().getName());
        roomDescArea.setText(Game.getLocation().getDesc());
        outputArea.append(Game.getInputLog());
        outputArea.append("\n"+text);
    }

}
