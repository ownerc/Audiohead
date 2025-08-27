package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private List<Media> musicList;

    public Catalog() {
        musicList = new ArrayList<>();
        musicCatalog();
    }

    private void musicCatalog() {
        musicList.add(new Music("Life in a Glasshouse", "Radiohead", 277, Genre.ROCK));
        musicList.add(new Music("I Might Be Wrong", "Radiohead", 294, Genre.ROCK));
        musicList.add(new Music("Bohemian Rhapsody", "Queen", 354, Genre.ROCK));
        musicList.add(new Music("As It Was", "Harry Styles", 167, Genre.POP));
        musicList.add(new Music("L'Amour de Ma Vie", "Billie Eilish", 535, Genre.POP));
        musicList.add(new Music("Clair de Lune", "Debussy", 300, Genre.CLASSICAL));
        musicList.add(new Podcast("Venus Podcast", "Venus Studio", 5400, Genre.POP));
        musicList.add(new Audiobook("Dom Casmurro", "Machado de Assis", 7200, Genre.CLASSICAL));
    }

    public List<Media> getAllMusic() {
        return musicList;
    }

    public void printAllMusic() {
        if (musicList.isEmpty()) {
            System.out.println("Não há músicas disponíveis no catálogo no momento.");
            return;
        }

        System.out.println("Músicas disponíveis no catálogo:");
        for (int i = 0; i < musicList.size(); i++) {
            System.out.println((i + 1) + ". " + musicList.get(i));
        }
    }

    public List<Media> searchByTitle(String title) {
        List<Media> result = new ArrayList<>();
        for (Media media : musicList) {
            if (media.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(media);
            }
        }
        return result;
    }

    public List<Media> searchByArtist(String artist) {
        List<Media> result = new ArrayList<>();
        for (Media media : musicList) {
            if (media.getArtist().toLowerCase().contains(artist.toLowerCase())) {
                result.add(media);
            }
        }
        return result;
    }

    public List<Media> searchByGenre(Genre genre) {
        List<Media> result = new ArrayList<>();
        for (Media media : musicList) {
            if (media.getGenre() == genre) {
                result.add(media);
            }
        }
        return result;
    }
}
