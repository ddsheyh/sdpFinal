package observer;

import strategy.RecommendationStrategy;
import strategy.PopularityStrategy;
import java.util.ArrayList;
import java.util.List;

public class MusicPlayer implements MusicSubject {
    private List<MusicObserver> observers = new ArrayList<>();
    private RecommendationStrategy strategy;
    private String currentTrack;

    public MusicPlayer() {
        this.strategy = new PopularityStrategy();
    }

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
        notifyObservers("Strategy changed to: " + strategy.getStrategyName());
    }
    public void playTrack(String track) {
        this.currentTrack = track;
        notifyObservers("Now playing: " + track);
    }
    public void showRecommendations(List<String> availableTracks) {
        System.out.println("    " + strategy.getStrategyName() +"    ");
        List<String> recommendations = strategy.getRecommendations(availableTracks);
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println((i + 1) +". " + recommendations.get(i));
        }
    }
    @Override
    public void subscribe(MusicObserver observer) {
        observers.add(observer);
    }
    @Override
    public void unsubscribe(MusicObserver observer) {
        observers.remove(observer);
    }
    @Override
    public void notifyObservers(String message) {
        for (MusicObserver observer : observers) {
            observer.update(message);
        }
    }
}
