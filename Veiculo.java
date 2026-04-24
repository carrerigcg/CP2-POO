public class Veiculo {
    // 1. Atributos sempre privados (Encapsulamento - Aula 03)
    private String placa;
    private double capacidadeKg;

    // 2. Construtor customizado (Aula 04) - obriga que todo Veiculo nasça com dados obrigatórios
    public Veiculo(String placa, double capacidadeKg) {
        this.setPlaca(placa);
        this.capacidadeKg = capacidadeKg; // capacidade é imutável como modelo na aula
    }

    // 3. Getter para placa
    public String getPlaca() {
        return this.placa;
    }

    // 4. Getter para capacidadeKg
    public double getCapacidadeKg() {
        return this.capacidadeKg;
    }

    // 5. Setter PRIVADO para placa com validação (Aula 03 - setter privado)
    private void setPlaca(String novaPlaca) {
        if (novaPlaca != null && !novaPlaca.trim().isEmpty()) {
            this.placa = novaPlaca;
        } else {
            System.out.println("Erro de Validação: A placa informada é inválida!");
        }
    }
    // capacidadeKg é IMUTÁVEL — não existe setter, como modelo na aula
}
