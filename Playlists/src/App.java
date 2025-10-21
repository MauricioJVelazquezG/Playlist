public class App {
    public static void main(String[] args) throws Exception {
        Playlist playlist = new Playlist();
        System.out.println("-----------------------");
        System.out.println("Playlist sin ingresar datos");
        playlist.printPlaylist();

        System.out.println("-----------------------");
        System.out.println("Ingresamos datos");
        playlist.addSong("Golden", 190);
        playlist.addSong("How its Done", 177);
        playlist.addSong("TakeDown", 182);
        playlist.addSong("Free", 187);
        playlist.printPlaylist(); 

        System.out.println("-----------------------");
        System.out.println("Duracion con Free");
        System.out.println("Duracion total: " + playlist.duracionT() + " segundos");

        System.out.println("-----------------------");
        System.out.println("Eliminamos Free y se muestra la playlist sin Free (Bellisima cancion)");
        playlist.removeSong("Free");
        playlist.printPlaylist();

        System.out.println("-----------------------");
        System.out.println("Ahora duracion sin Free");
        System.out.println("Duracion total: " + playlist.duracionT() + " segundos");

        System.out.println("-----------------------");
        System.out.println("VIVA LAS HUNTRIX");
        
    }
}
