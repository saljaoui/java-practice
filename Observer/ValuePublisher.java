import java.util.*;

public class ValuePublisher {
    private List<NumericBaseObserver> observers;

public ValuePublisher() {
    this.observers = new ArrayList<>();
}

    public void updateState(int value) {
    observers.forEach((observer) -> observer.updateState(value));
    }

    public void subscribe(NumericBaseObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NumericBaseObserver observer) {
        observers.remove(observer);
    }
}