import java.awt.*;
import javax.swing.*;

public class MainGUI extends JFrame {
    private Settings settings;
    private CareTaker caretaker;

 
    private JSlider volumeSlider;
    private JSlider brightnessSlider;
    private JCheckBox darkModeBox;
    private final JTextArea displayArea;

    public MainGUI() {
        settings = new Settings(50, 70, false);
        caretaker = new CareTaker();

        setTitle("Memento Pattern - Paramètres");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        
        add(new JLabel("Volume:"));
        volumeSlider = new JSlider(0, 100, 50);
        add(volumeSlider);

        add(new JLabel("Luminosité:"));
        brightnessSlider = new JSlider(0, 100, 70);
        add(brightnessSlider);

        darkModeBox = new JCheckBox("Mode Sombre");
        add(darkModeBox);

        
        JButton btnSave = new JButton("Sauvegarder");
        JButton btnApply = new JButton("Appliquer");
        JButton btnRestore = new JButton("Restaurer (Undo)");

        add(btnApply);
        add(btnSave);
        add(btnRestore);

     
        displayArea = new JTextArea(5, 30);
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea));

        updateDisplay("Prêt.");

       
        btnApply.addActionListener(e -> {
            settings.setSettings(volumeSlider.getValue(), brightnessSlider.getValue(), darkModeBox.isSelected());
            updateDisplay("Paramètres appliqués.");
        });

       
        btnSave.addActionListener(e -> {
            caretaker.push(settings.save());
            updateDisplay("État sauvegardé !");
        });

        
        btnRestore.addActionListener(e -> {
            SettingsMemento memento = caretaker.pop();
            if (memento != null) {
                settings.restore(memento);
                // Mettre à jour les curseurs de l'interface
                volumeSlider.setValue(settings.getVolume());
                brightnessSlider.setValue(settings.getBrightness());
                darkModeBox.setSelected(settings.isDarkMode());
                updateDisplay("Restauration réussie.");
            } else {
                updateDisplay("Aucune sauvegarde disponible.");
            }
        });

        setVisible(true);
    }

    private void updateDisplay(String message) {
        displayArea.setText(message + "\nActuel : " + settings.toString());
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}