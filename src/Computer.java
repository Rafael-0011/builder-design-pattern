public class Computer {
    private String cpu;
    private String gpu;
    private int ram;
    private int storage;
    private String monitor;
    private String keyboard;
    private String mouse;

    // Construtor privado - só o Builder pode acessar
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.monitor = builder.monitor;
        this.keyboard = builder.keyboard;
        this.mouse = builder.mouse;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram=" + ram + "GB" +
                ", storage=" + storage + "GB" +
                ", monitor='" + monitor + '\'' +
                ", keyboard='" + keyboard + '\'' +
                ", mouse='" + mouse + '\'' +
                '}';
    }

    // Builder class
    public static class Builder {
        private String cpu;
        private String gpu;
        private int ram;
        private int storage;
        private String monitor;
        private String keyboard;
        private String mouse;

        public Builder() {
            // Valores padrão
            this.cpu = "Intel i5";
            this.gpu = "Integrada";
            this.ram = 8;
            this.storage = 256;
            this.monitor = "1080p";
            this.keyboard = "Standard";
            this.mouse = "Standard";
        }

        public Builder withCPU(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder withGPU(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder withRAM(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder withStorage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder withMonitor(String monitor) {
            this.monitor = monitor;
            return this;
        }

        public Builder withKeyboard(String keyboard) {
            this.keyboard = keyboard;
            return this;
        }

        public Builder withMouse(String mouse) {
            this.mouse = mouse;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}

