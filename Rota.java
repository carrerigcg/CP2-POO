public class Rota {
    // Atributos de Associação (Aula 05) - Rota TEM UM Pacote e UM Veiculo
    private Pacote pacoteTransportado;
    private Veiculo veiculoUtilizado;

    // Construtor customizado para associar pacote e veiculo obrigatoriamente
    public Rota(Pacote pacoteTransportado, Veiculo veiculoUtilizado) {
        this.pacoteTransportado = pacoteTransportado;
        this.veiculoUtilizado = veiculoUtilizado;
    }

    // Getter para pacote
    public Pacote getPacoteTransportado() {
        return this.pacoteTransportado;
    }

    // Getter para veiculo
    public Veiculo getVeiculoUtilizado() {
        return this.veiculoUtilizado;
    }

    // Método que navega entre objetos associados (como na Aula 05)
    public void exibirResumo() {
        System.out.println("Levando pacote " + this.pacoteTransportado.getCodigo() +
                           " no veiculo " + this.veiculoUtilizado.getPlaca());
    }
}
