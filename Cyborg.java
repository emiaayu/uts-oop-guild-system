// Cyborg hanya mewarisi Agent
public class Cyborg extends Agent {

    // Constructor subclass
    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // Override ultimate skill cyborg
    @Override
    public void ultimateSkill() {

        // Menampilkan skill khusus cyborg
        System.out.println(name + " Menembakkan Laser Plasma!");
    }
}