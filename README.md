# FiapDelivery — Checkpoint 2: Refatoração OOP

## 📋 Descrição

Sistema de logística refatorado aplicando princípios de Orientação a Objetos:
- **Encapsulamento** (Aula 03)
- **Construtores** (Aula 04)
- **Herança e Associação** (Aula 05)

## 🏗️ Arquitetura

### Classes

```
Veiculo (classe mãe)
├── placa: String (private)
├── capacidadeKg: double (private, imutável)
├── Veiculo(placa, capacidadeKg)
├── getPlaca(): String
└── getCapacidadeKg(): double

Caminhao extends Veiculo
├── quantidadeEixos: int (private)
├── Caminhao(placa, capacidadeKg, quantidadeEixos)
└── getQuantidadeEixos(): int

Moto extends Veiculo
├── possuiBau: boolean (private)
├── Moto(placa, capacidadeKg, possuiBau)
└── getPossuiBau(): boolean

Pacote
├── codigo: String (private, imutável)
├── peso: double (private)
├── status: String (private)
├── Pacote(codigo, peso)
├── getCodigo(): String
├── getPeso(): double
├── getStatus(): String
└── atualizarStatus(novoStatus): void

Rota
├── pacoteTransportado: Pacote (private)
├── veiculoUtilizado: Veiculo (private)
├── Rota(pacote, veiculo)
├── getPacoteTransportado(): Pacote
├── getVeiculoUtilizado(): Veiculo
└── exibirResumo(): void

Principal
└── main(String[] args): void
```

## ✨ Características

### Encapsulamento
- Todos os atributos são `private`
- Acesso via getters públicos
- Setters privados com validação de negócio
- Atributos imutáveis sem setter

### Construtores
- Construtores customizados obrigatórios
- Seguem regra dos 3 parâmetros máximo (Clean Code)
- Estado inicial correto e validado
- Uso correto de `super()` para herança

### Herança
- `Veiculo` como classe mãe
- `Caminhao` e `Moto` herdam de `Veiculo`
- Reutilização de código (`placa`, `capacidadeKg`)
- Polimorfismo básico: `Rota` aceita qualquer `Veiculo`

### Associação
- `Rota` tem um `Pacote` e um `Veiculo`
- Passagem por referência no construtor
- Navegação entre objetos via getters
- Nomes significativos e descritivos

### Validações
- Placa não pode ser nula ou vazia
- Peso do pacote deve ser positivo
- Quantidade de eixos deve ser > 0
- Status do pacote atualizado controladamente

## 🚀 Como Rodar

```bash
# Compilar
javac *.java

# Executar
java Principal
```

## 📊 Avaliação

**Nota: 9.0/10**

| Critério | Status |
|----------|--------|
| Encapsulamento | ✅ 10/10 |
| Construtores | ✅ 10/10 |
| Herança | ✅ 10/10 |
| Associação | ✅ 10/10 |
| Clean Code | ✅ 10/10 |
| **Deduções** | |
| Falta diagrama UML (Astah) | -0.5 |
| Testes limitados | -0.5 |

## 📚 Referências

- Aula 03: Encapsulamento (Getters e Setters)
- Aula 04: Construtores
- Aula 05: Associação de Objetos

---

**Professor:** Ygor Anjos  
**Disciplina:** Object-Oriented Programming  
**Instituição:** FIAP
