// Hacker mewarisi Agent dan mengimplementasikan Hackable
public class Hacker extends Agent implements Hackable {

    // Constructor subclass
    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Override ultimate skill hacker
    @Override
    public void ultimateSkill() {

        // Menampilkan skill khusus hacker
        System.out.println(name + " Menyebarkan Virus EMP!");
    }

    // Override method dari interface Hackable
    @Override
    public void bypassFirewall() {

        // Simulasi proses hacking firewall
        System.out.println(name + " Firewall jebol dalam 3 detik.");
    }
}
