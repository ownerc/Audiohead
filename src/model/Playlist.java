package model;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private List<Media> medias;

    public Playlist(String name) {
        this.name = name;
        this.medias = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Media> getMedias() {
        return medias;
    }

    public void addMedia(Media media) {
        medias.add(media);
    }

    public void removeMedia(Media media) {
        medias.remove(media);
    }

    public int getTotalDuration() {
        int total = 0;
        for (Media media : medias) {
            total += media.getDuration();
        }
        return total;

    }
    public void printPlaylist() {
        if (medias.isEmpty()) {
            System.out.println("A sua playlist \"" + name + "\" está sem músicas.");
            return;
        }

        System.out.println("Adicionado à playlist\"" + name + "\":");
        for (int i = 0; i < medias.size(); i++) {
            System.out.println((i + 1) + ". " + medias.get(i));
        }

        int total = getTotalDuration();
        int minutes = total / 60;
        int seconds = total % 60;
        System.out.println("Duração: " + minutes + "m " + seconds + "s");
    }
}
