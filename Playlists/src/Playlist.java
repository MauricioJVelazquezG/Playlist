public class Playlist {
    Node head;

    public void addSong(String name, int duracion) {
        Node newNode = new Node(name, duracion);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void removeSong (String name) {
        if (head == null) return;

        if (head.name.equals(name)) {
            head = head.next;
            return;
        }
        
        Node current = head;
        while (current.next != null && !current.next.name.equals(name)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }
    
    public void printPlaylist() {
        Node current = head;
        if (current == null) {
            System.out.println("La playlist esta vacia, agregale cancioneeeees");
            return;
        }
        while (current != null) {
            System.out.println("La cancion: " + current.name + ", dura: " + current.duracion + " segundos");
            current = current.next;
        }
    }

    public int duracionT() {
        int total = 0;
        Node current = head;
        while (current != null) {
            total = total + current.duracion;
            current = current.next;
        }
        return total;
    }
    
}
