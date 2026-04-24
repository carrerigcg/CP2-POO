public class Pacote {
    // Atributos privados (Encapsulamento - Aula 03)
    private String codigo;
    private double peso;
    private String status;

    // Construtor customizado (Aula 04)
    public Pacote(String codigo, double peso) {
        this.codigo = codigo;
        this.setPeso(peso);
        this.status = "Pendente";
    }

    // Getter para codigo
    public String getCodigo() {
        return this.codigo;
    }

    // Getter para peso
    public double getPeso() {
        return this.peso;
    }

    // Getter para status
    public String getStatus() {
        return this.status;
    }

    // Setter para peso com validação
    private void setPeso(double novoPeso) {
        if (novoPeso > 0) {
            this.peso = novoPeso;
        } else {
            System.out.println("Erro de Validação: O peso do pacote deve ser positivo!");
        }
    }

    // Método para atualizar status do pacote
    public void atualizarStatus(String novoStatus) {
        if (novoStatus != null && !novoStatus.trim().isEmpty()) {
            this.status = novoStatus;
        } else {
            System.out.println("Erro de Validação: O status informado é inválido!");
        }
    }
}
