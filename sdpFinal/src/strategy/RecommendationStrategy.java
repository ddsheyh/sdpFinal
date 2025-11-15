package strategy;

import java.util.List;

public interface RecommendationStrategy {
    List<String> getRecommendations(List<String> availableTracks);
    String getStrategyName();
}
