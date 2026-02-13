import java.util.Stack;

public class CareTaker {
    private Stack<SettingsMemento> history = new Stack<>();

    public void push(SettingsMemento memento) {
        history.push(memento); 
    }

    public SettingsMemento pop() {
        if (!history.isEmpty()) {
            return history.pop(); 
        }
        return null; 
    }
}