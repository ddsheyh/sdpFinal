package observer;

public interface MusicSubject {
    void subscribe(MusicObserver observer);
    void unsubscribe(MusicObserver observer);
    void notifyObservers(String message);
}
