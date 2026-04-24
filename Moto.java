public class Moto extends Veiculo {
    // Atributo específico de Moto
    private boolean possuiBau;

    // Construtor com chamada ao construtor da classe mãe
    public Moto(String placa, double capacidadeKg, boolean possuiBau) {
        super(placa, capacidadeKg);
        this.possuiBau = possuiBau;
    }

    // Getter para possuiBau
    public boolean getPossuiBau() {
        return this.possuiBau;
    }
}
