package factory;

public class MusicFactory {
    public static MusicItem createMusic(String type, String title, String artist) {
        return new MusicItem(type, title, artist);
    }

    public static class MusicItem {
        private String type;
        private String title;
        private String artist;
        public MusicItem(String type, String title, String artist) {
            this.type = type;
            this.title = title;
            this.artist = artist;
        }

        public void play() {
            System.out.println("Playing " +type + ": " + title +" by " + artist);
        }
    }
}
