public class Settings {
    private int volume;
    private int brightness;
    private boolean darkMode;

    public Settings(int volume, int brightness, boolean darkMode) {
        this.volume = volume;
        this.brightness = brightness;
        this.darkMode = darkMode;
    }

    public void setSettings(int volume, int brightness, boolean darkMode) {
        this.volume = volume;
        this.brightness = brightness;
        this.darkMode = darkMode;
    }

    
    public int getVolume() { 
        return volume; 
    }

    public int getBrightness() { 
        return brightness; 
    }

    public boolean isDarkMode() { 
        return darkMode; 
    }
    

    public SettingsMemento save() {
        return new SettingsMemento(volume, brightness, darkMode);
    }

    public void restore(SettingsMemento memento) {
        if (memento != null) {
            this.volume = memento.getVolume();
            this.brightness = memento.getBrightness();
            this.darkMode = memento.isDarkMode();
        }
    }

    @Override
    public String toString() {
        return "Volume: " + volume + ", Brightness: " + brightness + ", Dark Mode: " + darkMode;
    }
}