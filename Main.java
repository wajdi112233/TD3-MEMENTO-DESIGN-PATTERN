public class Main {
    public static void main(String[] args) {
        Settings settings = new Settings(50, 70, false);
        CareTaker history = new CareTaker();

        System.out.println("État initial : " + settings);

        history.push(settings.save());

        settings.setSettings(80, 20, true);
        System.out.println("Après modification : " + settings);

        System.out.println("\n--- Annulation (Restauration) ---");
        
        SettingsMemento previousState = history.pop();
        if (previousState != null) {
            settings.restore(previousState);
        }
        
        System.out.println("État restauré : " + settings);
    }
}