import builder.PlaylistBuilder;
import factory.MusicFactory;
import strategy.*;
import observer.*;
import decorator.*;
import facade.MusicLibraryFacade;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MusicLibraryFacade musicApp = new MusicLibraryFacade();
        musicApp.demonstrateFeatures();

        System.out.println("\n4) Observer pattern (Real time notifications):");
        MusicPlayer player = new MusicPlayer();
        MusicObserver user1 = new MusicObserver() {
            @Override
            public void update(String message) {
                System.out.println("User1 notified: " + message);
            }
        };
        MusicObserver user2 = new MusicObserver() {
            @Override
            public void update(String message) {
                System.out.println("User2 notified: " + message);
            }
        };
        player.subscribe(user1);
        player.subscribe(user2);
        player.playTrack("Қайда? - Ерке Есмахан");

        System.out.println("\n5) Strategy pattern (Recommendations):");
        List<String> availableTracks = Arrays.asList(
                "Знаешь ли ты - МакSим",
                "Мало тебя - SEREBRO",
                "JIGGA JUICE - luvdakash"
        );
        player.showRecommendations(availableTracks);
        RecommendationStrategy genreStrategy = new GenreStrategy();
        player.setStrategy(genreStrategy);
        player.showRecommendations(availableTracks);
    }
}
