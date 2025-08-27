package exception;

public class EmptyPlaylistException extends Exception {
    public EmptyPlaylistException(String playlistName) {
        super("A sua playlist \"" + playlistName + "\" está vazia.");
    }
}