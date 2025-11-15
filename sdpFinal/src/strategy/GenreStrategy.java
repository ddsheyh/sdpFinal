package strategy;

import java.util.ArrayList;
import java.util.List;

public class GenreStrategy implements RecommendationStrategy{
    @Override
    public List<String> getRecommendations(List<String> availableTracks) {
        List<String> recommendations = new ArrayList<>();
        recommendations.add("NOBODY - Aarne, Toxi$, BigBabyTape (Russian Rap)");
        recommendations.add("Водка 3 - Джон Гарик (Russian Rap)");
        recommendations.add("ZERO TOLER - GONE.Fludd (Russian Rap)");
        return recommendations;
    }

    @Override
    public String getStrategyName() {
        return "Genre-based recommendations";
    }
}
