import javax.swing.*;
import java.awt.*;

public class RadioButtonDemo extends JFrame {
    private JLabel imageLabel;
    
    public RadioButtonDemo() {
        
        setTitle("RadioButtonDemo");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        
        
        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig", true);
        
        
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);
        
        
        bird.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You selected: Bird");
            ImageIcon icon = new ImageIcon("bird.jpeg");  
            imageLabel.setIcon(icon);
        });
        
        cat.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You selected: Cat");
            ImageIcon icon = new ImageIcon("cat.jpg.jpg");
            imageLabel.setIcon(icon);
        });
        
        dog.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You selected: Dog");
            ImageIcon icon = new ImageIcon("dog.jpeg");
            imageLabel.setIcon(icon);
        });
        
        rabbit.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You selected: Rabbit");
            ImageIcon icon = new ImageIcon("rabbit.jpg");  
            imageLabel.setIcon(icon);
        });
        
        pig.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You selected: Pig");
            ImageIcon icon = new ImageIcon("pig. jpg.png");  
            imageLabel.setIcon(icon);
        });
        
        
        buttonPanel.add(bird);
        buttonPanel.add(cat);
        buttonPanel.add(dog);
        buttonPanel.add(rabbit);
        buttonPanel.add(pig);
        
        
        add(buttonPanel, BorderLayout.SOUTH);
        add(imageLabel, BorderLayout.CENTER);
        
        
        ImageIcon pigIcon = new ImageIcon("pig jpg");
        imageLabel.setIcon(pigIcon);
    }
        public static void main(String[] args) {
        RadioButtonDemo demo = new RadioButtonDemo();
        demo.setVisible(true);
    }
}