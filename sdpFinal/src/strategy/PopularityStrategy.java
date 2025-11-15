package strategy;

import java.util.ArrayList;
import java.util.List;

public class PopularityStrategy implements RecommendationStrategy {
    @Override
    public List<String> getRecommendations(List<String> availableTracks) {
        List<String> recommendations = new ArrayList<>();
        recommendations.add("не расслабляйся - Скриптонит (Popular)");
        recommendations.add("APT. - Rosé, Bruno Mars (Popular)");
        recommendations.add("Past Won't Leave My Bed - Joji (Popular)");
        return recommendations;
    }

    @Override
    public String getStrategyName() {
        return "Popular tracks";
    }
}
