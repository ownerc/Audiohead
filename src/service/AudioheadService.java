package service;

import exception.EmptyFieldException;
import exception.InvalidPlaylistException;
import exception.InvalidMusicException;
import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AudioheadService {
    private final Catalog catalog;
    private final User user;
    private final Scanner scanner;

    public AudioheadService(User user) {
        this.catalog = new Catalog();
        this.user = user;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\nMenu");
            System.out.println("1. Catálogo de músicas");
            System.out.println("2. Nova playlist");
            System.out.println("3. Suas playlists");
            System.out.println("4. Adicionar à playlist");
            System.out.println("5. Remover da playlist");
            System.out.println("6. Acessar uma playlist");
            System.out.println("7. Buscar no catálogo");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewCatalog();
                    break;
                case "2":
                    try {
                        createPlaylist();
                    } catch (EmptyFieldException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "3":
                    viewPlaylists();
                    break;
                case "4":
                    addMusicToPlaylist();
                    break;
                case "5":
                    removeMusicFromPlaylist();
                    break;
                case "6":
                    viewPlaylistContent();
                    break;
                case "7":
                    try {
                        searchCatalog();
                    } catch (EmptyFieldException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "8":
                    running = false;
                    System.out.println("Encerrando. Agradecemos por usar o Audiohead. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void viewCatalog() {
        catalog.printAllMusic();
    }

    private void createPlaylist() throws EmptyFieldException {
        System.out.print("Nome da playlist: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            throw new EmptyFieldException("O nome da playlist não pode estar vazio.");
        }
        Playlist playlist = new Playlist(name);
        user.addPlaylist(playlist);
        System.out.println("Playlist \"" + name + "\" criada com sucesso.");
    }

    private void viewPlaylists() {
        if (user.getPlaylists().isEmpty()) {
            System.out.println("Você ainda não tem playlists.");
            return;
        }

        System.out.println("Suas playlists:");
        for (int i = 0; i < user.getPlaylists().size(); i++) {
            System.out.println((i + 1) + ". " + user.getPlaylists().get(i).getName());
        }
    }

    private void addMusicToPlaylist() {
        if (!hasPlaylists()) return;

        try {
            Playlist playlist = selectPlaylist();
            catalog.printAllMusic();
            System.out.print("Insira o número da mídia que deseja adicionar: ");
            int index = parseIndex(scanner.nextLine(), catalog.getAllMusic().size());

            if (index == -1) throw new InvalidMusicException("Os dados inseridos são inválidos.");

            Media media = catalog.getAllMusic().get(index);
            playlist.addMedia(media);
            System.out.println("Adicionado à playlist.");
        } catch (InvalidPlaylistException | InvalidMusicException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeMusicFromPlaylist() {
        if (!hasPlaylists()) return;

        try {
            Playlist playlist = selectPlaylist();

            if (playlist.getMedias().isEmpty()) {
                System.out.println("Essa playlist está vazia.");
                return;
            }

            playlist.printPlaylist();
            System.out.print("Escolha o número da mídia para remover: ");
            int index = parseIndex(scanner.nextLine(), playlist.getMedias().size());

            if (index == -1) throw new InvalidMusicException("Mídia inválida.");

            Media media = playlist.getMedias().get(index);
            playlist.removeMedia(media);
            System.out.println("Mídia removida da playlist.");
        } catch (InvalidPlaylistException | InvalidMusicException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewPlaylistContent() {
        if (!hasPlaylists()) return;

        try {
            Playlist playlist = selectPlaylist();
            playlist.printPlaylist();
        } catch (InvalidPlaylistException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchCatalog() throws EmptyFieldException {
        System.out.println("\nBuscar por:");
        System.out.println("1. Título");
        System.out.println("2. Artista");
        System.out.println("3. Gênero");
        System.out.print("Escolha uma opção: ");
        String option = scanner.nextLine();

        List<Media> results = new ArrayList<>();

        switch (option) {
            case "1":
                System.out.print("Digite parte do título: ");
                String title = scanner.nextLine();
                if (title.trim().isEmpty()) throw new EmptyFieldException("O título não pode estar vazio.");
                results = catalog.searchByTitle(title);
                break;
            case "2":
                System.out.print("Digite parte do nome do artista: ");
                String artist = scanner.nextLine();
                if (artist.trim().isEmpty()) throw new EmptyFieldException("O nome do artista não pode estar vazio.");
                results = catalog.searchByArtist(artist);
                break;
            case "3":
                System.out.print("Escolha o gênero (ex: ROCK, POP, MPB, JAZZ...): ");
                String genreInput = scanner.nextLine().toUpperCase();
                try {
                    Genre genre = Genre.valueOf(genreInput);
                    results = catalog.searchByGenre(genre);
                } catch (IllegalArgumentException e) {
                    System.out.println("Gênero inválido.");
                    return;
                }
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }

        if (results.isEmpty()) {
            System.out.println("Nenhuma mídia encontrada.");
        } else {
            System.out.println("Resultados encontrados:");
            for (Media media : results) {
                System.out.println("- " + media);
            }
        }
    }

    private boolean hasPlaylists() {
        if (user.getPlaylists().isEmpty()) {
            System.out.println("Você ainda não tem playlists.");
            return false;
        }
        return true;
    }

    private Playlist selectPlaylist() throws InvalidPlaylistException {
        System.out.println("Escolha a playlist:");
        for (int i = 0; i < user.getPlaylists().size(); i++) {
            System.out.println((i + 1) + ". " + user.getPlaylists().get(i).getName());
        }

        int index = parseIndex(scanner.nextLine(), user.getPlaylists().size());
        if (index == -1) throw new InvalidPlaylistException("Playlist inválida.");
        return user.getPlaylists().get(index);
    }

    private int parseIndex(String input, int size) {
        try {
            int index = Integer.parseInt(input) - 1;
            if (index < 0 || index >= size) {
                System.out.println("Opção inválida.");
                return -1;
            }
            return index;
        } catch (NumberFormatException e) {
            System.out.println("A informação inserida é inválida.");
            return -1;
        }
    }
}
