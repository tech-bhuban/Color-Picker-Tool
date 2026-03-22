
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorPicker extends JFrame {
    private JPanel colorPanel;
    private JSlider redSlider, greenSlider, blueSlider;
    private JLabel rgbLabel, hexLabel;
    
    public ColorPicker() {
        setTitle("Color Picker Tool");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Color display panel
        colorPanel = new JPanel();
        colorPanel.setPreferredSize(new Dimension(300, 150));
        colorPanel.setBackground(Color.BLACK);
        add(colorPanel, BorderLayout.NORTH);
        
        // RGB sliders
        JPanel sliderPanel = new JPanel(new GridLayout(3, 1));
        
        redSlider = createSlider("Red", 0, 255);
        greenSlider = createSlider("Green", 0, 255);
        blueSlider = createSlider("Blue", 0, 255);
        
        sliderPanel.add(redSlider);
        sliderPanel.add(greenSlider);
        sliderPanel.add(blueSlider);
        add(sliderPanel, BorderLayout.CENTER);
        
        // Info panel
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        rgbLabel = new JLabel("RGB: (0,0,0)", JLabel.CENTER);
        hexLabel = new JLabel("HEX: #000000", JLabel.CENTER);
        infoPanel.add(rgbLabel);
        infoPanel.add(hexLabel);
        add(infoPanel, BorderLayout.SOUTH);
        
        // Add listeners
        redSlider.addChangeListener(e -> updateColor());
        greenSlider.addChangeListener(e -> updateColor());
        blueSlider.addChangeListener(e -> updateColor());
    }
    
    private JSlider createSlider(String name, int min, int max) {
        JSlider slider = new JSlider(min, max, 0);
        slider.setBorder(BorderFactory.createTitledBorder(name));
        slider.setMajorTickSpacing(50);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        return slider;
    }
    
    private void updateColor() {
        int r = redSlider.getValue();
        int g = greenSlider.getValue();
        int b = blueSlider.getValue();
        
        Color color = new Color(r, g, b);
        colorPanel.setBackground(color);
        
        rgbLabel.setText(String.format("RGB: (%d,%d,%d)", r, g, b));
        hexLabel.setText(String.format("HEX: #%02X%02X%02X", r, g, b));
    }
    
    public static void main(String[] args) {
        new ColorPicker().setVisible(true);
    }
}
