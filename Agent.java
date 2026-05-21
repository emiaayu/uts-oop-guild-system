// Abstract class sebagai parent semua agent
public abstract class Agent {

    // Protected agar bisa diwariskan ke subclass
    protected String name;

    // Private untuk encapsulation
    private int hp;

    // Constructor untuk inisialisasi data agent
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi exception
    public void setHp(int hp) throws DeadAgentException {

        // Validasi jika HP kurang dari atau sama dengan 0
        if (hp <= 0) {

            // Throw custom exception jika agent mati
            throw new DeadAgentException(this.name + " telah mati!");
        }

        // Jika valid maka HP diupdate
        this.hp = hp;
    }

    // Method abstract wajib dioverride subclass
    public abstract void ultimateSkill();
}
