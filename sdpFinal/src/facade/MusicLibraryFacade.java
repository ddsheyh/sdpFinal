package facade;

import builder.PlaylistBuilder;
import decorator.*;
import factory.MusicFactory;
import java.util.Arrays;
import java.util.List;

public class MusicLibraryFacade {
    public void demonstrateFeatures() {
        System.out.println("    Music Streaming Service    ");

        System.out.println("\n1) Factory pattern (Creating music items:");
        MusicFactory.MusicItem song = MusicFactory.createMusic("song", "ПанкРок", "OG Buda");
        MusicFactory.MusicItem album = MusicFactory.createMusic("album", "ОБА", "MAYOT");
        song.play();
        album.play();

        System.out.println("\n2) Builder pattern (Creating playlist):");
        new PlaylistBuilder()
                .setName("\"Old swagga\"")
                .addTrack("Ева - Винтаж")
                .addTrack("Маршрутка - IOWA")
                .build();

        System.out.println("\n3) Decorator pattern (Audio effects): ");
        String originalAudio = "Йупи Йо - Scally Milano, 163ONMYNECK, MAYOT";
        AudioEffect bassboost = new BassBoostEffect();
        AudioEffect reverb = new ReverbEffect();
        System.out.println("Original: " + originalAudio);
        System.out.println("Bassboosted: " + bassboost.applyEffect(originalAudio));
        System.out.println("Reverbed: " + reverb.applyEffect(originalAudio));
        System.out.println("With both: " + bassboost.applyEffect(bassboost.applyEffect(originalAudio)));
    }
}
