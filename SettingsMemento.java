public class SettingsMemento {
    private final int volume;
    private final int brightness;
    private final boolean darkMode;

    public SettingsMemento(int volume, int brightness, boolean darkMode) {
        this.volume = volume;
        this.brightness = brightness;
        this.darkMode = darkMode;
    } 

    public int getVolume() { return volume; }
    public int getBrightness() { return brightness; }
    public boolean isDarkMode() { return darkMode; }
}