public class Principal {
    public static void main(String[] args) {
        // 1. Criar um Caminhao com construtor (Aula 04) - nasce com dados obrigatórios
        Caminhao caminhao = new Caminhao("ABC1234", 5000.0, 3);

        // 2. Criar um Pacote com construtor (Aula 04)
        Pacote pacote = new Pacote("BR999", 10.5);

        // 3. Criar uma Rota associando Pacote e Veiculo (Aula 05 - Associação)
        Rota rota = new Rota(pacote, caminhao);

        // 4. Exibir resumo da rota
        rota.exibirResumo();

        // 5. Demonstrar acesso seguro via getters (Encapsulamento - Aula 03)
        System.out.println("Pacote: " + rota.getPacoteTransportado().getCodigo());
        System.out.println("Veiculo: " + rota.getVeiculoUtilizado().getPlaca());
        System.out.println("Status do pacote: " + rota.getPacoteTransportado().getStatus());

        // 6. Atualizar status do pacote de forma segura
        rota.getPacoteTransportado().atualizarStatus("Entregue");
        System.out.println("Novo status: " + rota.getPacoteTransportado().getStatus());

        // 7. Demonstrar que Rota agora aceita qualquer Veiculo (Herança)
        Moto moto = new Moto("XYZ9876", 500.0, true);
        Rota rotaMoto = new Rota(pacote, moto);
        rotaMoto.exibirResumo();
    }
}
