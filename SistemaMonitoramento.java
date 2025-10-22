public class SistemaMonitoramento {

    // Classe que representa um sensor genérico
    static class Sensor implements Runnable {
        private String tipo; // tipo do sensor (temperatura, umidade, etc.)
        private int leituras; // quantas vezes o sensor vai ler (pra não ser infinito)

        public Sensor(String tipo, int leituras) {
            this.tipo = tipo;
            this.leituras = leituras;
        }

        @Override
        public void run() {
            for (int i = 1; i <= leituras; i++) {
                double valor = gerarLeitura();
                System.out.printf("[%s] Leitura %d: %.2f%n", tipo, i, valor);
                try {
                    Thread.sleep(2000); // pausa de 2 segundos
                } catch (InterruptedException e) {
                    System.out.println(tipo + " interrompido!");
                }
            }
            System.out.println(">> " + tipo + " finalizado!");
        }

        // Gera valores simulando sensores reais
        private double gerarLeitura() {
            switch (tipo.toLowerCase()) {
                case "temperatura":
                    return 20 + Math.random() * 10; // 20 a 30 °C
                case "umidade":
                    return 40 + Math.random() * 30; // 40% a 70%
                case "pressão":
                    return 900 + Math.random() * 100; // 900 a 1000 hPa
                default:
                    return 0;
            }
        }
    }

    public static void main(String[] args) {
        // Criar as 3 threads (sensores)
        Thread sensorTemp = new Thread(new Sensor("Temperatura", 5));
        Thread sensorUmid = new Thread(new Sensor("Umidade", 5));
        Thread sensorPress = new Thread(new Sensor("Pressão", 5));

        // Iniciar as threads
        sensorTemp.start();
        sensorUmid.start();
        sensorPress.start();

        // Aguardar todas terminarem
        try {
            sensorTemp.join();
            sensorUmid.join();
            sensorPress.join();
        } catch (InterruptedException e) {
            System.out.println("Thread principal interrompida!");
        }

        System.out.println("✅ Todas as leituras finalizadas. Sistema encerrado!");
    }
}
