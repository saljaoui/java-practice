import java.util.List;

public class HexaBaseObserver implements NumericBaseObserver {
    private List<String> events;

    public void updateState(int state) {
        events.add(Integer.toHexString(state));
    }

    public List<String> getEvents() {
         return this.events;
    }

}