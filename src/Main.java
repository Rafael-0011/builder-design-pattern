public class Main {
    public static void main(String[] args) {
        System.out.println("=== PADRÃO BUILDER ===\n");

        // Exemplo 1: Computador básico com valores padrão
        System.out.println("--- Computador Básico (com padrões) ---");
        Computer basicComputer = new Computer.Builder()
                .build();
        System.out.println(basicComputer);

        System.out.println();

        // Exemplo 2: Computador gamer
        System.out.println("--- Computador Gamer ---");
        Computer gamerComputer = new Computer.Builder()
                .withCPU("Intel i9 12900K")
                .withGPU("NVIDIA RTX 4090")
                .withRAM(64)
                .withStorage(2000)
                .withMonitor("4K 144Hz")
                .withKeyboard("Mecânico RGB")
                .withMouse("Gaming Pro")
                .build();
        System.out.println(gamerComputer);

        System.out.println();

        // Exemplo 3: Computador para trabalho
        System.out.println("--- Computador para Trabalho ---");
        Computer workComputer = new Computer.Builder()
                .withCPU("Intel i7 12700")
                .withGPU("RTX 3060")
                .withRAM(32)
                .withStorage(512)
                .withMonitor("2K UltraWide")
                .withKeyboard("Ergonômico")
                .withMouse("Silencioso")
                .build();
        System.out.println(workComputer);

        System.out.println();

        // Exemplo 4: Computador para desenvolvimento
        System.out.println("--- Computador para Desenvolvimento ---");
        Computer devComputer = new Computer.Builder()
                .withCPU("Intel i7 12700K")
                .withGPU("RTX 3070")
                .withRAM(64)
                .withStorage(1000)
                .withMonitor("2K 27 polegadas")
                .withKeyboard("Mecânico")
                .withMouse("Vertical")
                .build();
        System.out.println(devComputer);

        System.out.println();

        // Exemplo 5: Computador personalizado
        System.out.println("--- Computador Personalizado (parcialmente configurado) ---");
        Computer customComputer = new Computer.Builder()
                .withCPU("AMD Ryzen 9 5950X")
                .withRAM(128)
                .build();
        System.out.println(customComputer);

        System.out.println();

        // Demonstração da vantagem do Builder
        System.out.println("--- Vantagens do padrão Builder ---");
        System.out.println("✓ Código legível e fluente");
        System.out.println("✓ Fácil adicionar novos atributos");
        System.out.println("✓ Valores padrão automáticos");
        System.out.println("✓ Sem necessidade de múltiplos construtores");
        System.out.println("✓ Construção passo a passo");
    }
}

