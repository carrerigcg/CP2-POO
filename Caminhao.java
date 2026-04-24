public class Caminhao extends Veiculo {
    // Atributo específico de Caminhao
    private int quantidadeEixos;

    // Construtor com chamada ao construtor da classe mãe
    public Caminhao(String placa, double capacidadeKg, int quantidadeEixos) {
        super(placa, capacidadeKg);
        this.setQuantidadeEixos(quantidadeEixos);
    }

    // Getter para quantidadeEixos
    public int getQuantidadeEixos() {
        return this.quantidadeEixos;
    }

    // Setter com validação para quantidadeEixos
    private void setQuantidadeEixos(int eixos) {
        if (eixos > 0) {
            this.quantidadeEixos = eixos;
        } else {
            System.out.println("Erro de Validação: A quantidade de eixos deve ser maior que zero!");
        }
    }
}
