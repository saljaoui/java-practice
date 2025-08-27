import java.util.List;

public class BinaryBaseObserver implements NumericBaseObserver {
    private List<String> events;

    public void updateState(int state) {
        events.add(Integer.toBinaryString(state));
    }

    public List<String> getEvents() {
        return this.events;
    }

}