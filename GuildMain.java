public class GuildMain {

    public static void main(String[] args) {

        // Upcasting object Hacker dan Cyborg ke tipe Agent
        Agent[] guildAgents = {
            new Hacker("Zero", 100),
            new Cyborg("Titan", 150)
        };

        // Looping untuk menjalankan polymorphism
        for (Agent agent : guildAgents) {

            // Menjalankan method override masing-masing object
            agent.ultimateSkill();

            // Mengecek apakah object merupakan Hacker
            if (agent instanceof Hackable) {

                // Downcasting ke interface Hackable
                Hackable hackerAgent = (Hackable) agent;

                // Menjalankan method khusus Hacker
                hackerAgent.bypassFirewall();
            }

            System.out.println();
        }

        // TRY CATCH untuk menangani custom exception
        try {

            // Mengurangi HP agent pertama hingga minus
            System.out.println("Mengurangi HP Zero...");

            // Setter akan melempar exception karena HP <= 0
            guildAgents[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Menangkap custom exception agar program tidak crash
            System.out.println("Exception Tertangkap: " + e.getMessage());
        }

        // Program tetap berjalan setelah exception
        System.out.println("Sistem Guild tetap berjalan...");
    }
}
