package builder;

import java.util.ArrayList;
import java.util.List;

public class PlaylistBuilder {
    private String name;
    private List<String> tracks = new ArrayList<>();

    public PlaylistBuilder setName(String name) {
        this.name = name;
        return this;
    }
    public PlaylistBuilder addTrack(String track) {
        tracks.add(track);
        return this;
    }
    public void build() {
        System.out.println("Built playlist: "+ name + " with tracks: " + tracks);
    }
}
