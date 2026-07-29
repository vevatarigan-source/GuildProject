public class GuildMain {

    public static void main(String[] args) {

        // Upcasting (Polymorphism)
        Agent[] agents = {
            new Hacker("Ghost", 100),
            new Cyborg("Titan", 120)
        };

        System.out.println("=== Ultimate Skill ===");

        for (Agent agent : agents) {

            System.out.println("Agent : " + agent.name);
            agent.ultimateSkill();

            // instanceof + Downcasting
            if (agent instanceof Hackable) {
                Hackable hacker = (Hackable) agent;
                hacker.bypassFirewall();
            }

            System.out.println();
        }

        // Try-Catch Custom Exception
        try {
            System.out.println("=== Simulasi Pertempuran ===");

            System.out.println("HP Awal : " + agents[0].getHp());

            agents[0].setHp(50);
            System.out.println("HP Setelah Diserang : " + agents[0].getHp());

            // HP menjadi minus
            agents[0].setHp(-20);

            System.out.println("Program selesai.");
        } catch (DeadAgentException e) {
            System.out.println("Custom Exception Tertangkap!");
            System.out.println(e.getMessage());
        }

        System.out.println("Game tetap berjalan.");
    }
}