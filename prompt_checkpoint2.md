# PROMPT — Checkpoint 2: Refatoração FiapDelivery
## FIAP · Object-Oriented Programming · Prof. Ygor Anjos

---

## ⛔ REGRA ABSOLUTA — LEIA ANTES DE QUALQUER COISA

**VOCÊ SÓ PODE USAR O QUE ESTÁ ESCRITO NESTAS AULAS.**

- ❌ Não use Interfaces
- ❌ Não use classes Abstract
- ❌ Não use Generics
- ❌ Não use Collections (ArrayList, List, etc.)
- ❌ Não use Enums
- ❌ Não use Lambdas
- ❌ Não use Stream API
- ❌ Não use nenhum padrão de projeto (Design Patterns)
- ❌ Não use nenhum conceito que não esteja explicitamente ensinado nas aulas abaixo

**Se um conceito não aparece nas aulas do Prof. Ygor Anjos descritas neste prompt, ele NÃO deve aparecer no código. Ponto final.**

---

## CONTEXTO DAS AULAS (ÚNICA FONTE DE VERDADE)

Você é um assistente que vai resolver um checkpoint universitário. O código gerado deve refletir **exatamente** o que foi ensinado em aula — nem mais, nem menos. O professor avalia se o aluno aplicou o conteúdo das aulas, não se o aluno conhece recursos avançados da linguagem.

---

### AULA 03 — Encapsulamento
**Foco:** Java, Segurança de Dados, Clean Code

**Conceitos ensinados:**
- **Encapsulamento:** esconder os detalhes internos do objeto e proteger seus dados.
- **Modificadores de Acesso:** `public` (acessível por qualquer classe) e `private` (acessível apenas dentro da própria classe).
- **Getters e Setters:** métodos padronizados para ler (`get`) e alterar (`set`) atributos de forma segura.

**Regra de Ouro:** Nunca deixe outras classes mexerem diretamente nos atributos do objeto. Todos os atributos de classe começam como `private`.

**Padrão de Nomenclatura (Clean Code):**
- Getters: `getNomeDoAtributo()`
- Setters: `setNomeDoAtributo()`
- Segue o padrão CamelCase.

**Setters Privados:**
- Um setter pode ser `private` quando a lógica de negócio exige que ele só seja chamado internamente.
- Exemplo: `setSaldo` é `private`, pois o saldo só muda via `adicionarSaldo()` ou `pagarViagem()`.
- **Não crie Setters cegamente:** se um atributo nunca deve ser alterado após criado (imutável), ele NÃO deve ter setter. Exemplo: `modelo` de um veículo não muda na vida real.

**Exemplo de Regra no Setter (validação):**
```java
private void setSaldo(double valor) {
    if (valor >= 0) {
        this.saldo = valor;
    } else {
        System.out.println("Erro de Segurança: Tentativa de definir saldo negativo bloqueada!");
    }
}
```

---

### AULA 04 — Construtores
**Foco:** Inicialização Obrigatória, Clean Code e Java

**Conceitos ensinados:**
- **Construtor Padrão (Default):** o `()` vazio que o Java cria automaticamente quando nenhum construtor é definido.
- **Construtor Customizado:** a regra de nascimento que o desenvolvedor define, obrigando que o objeto já nasça com dados essenciais.
- **Estado Inicial:** como o objeto deve estar configurado no exato momento em que é criado com `new`.

**Regras de Ouro do Construtor em Java:**
1. Ele tem **exatamente o mesmo nome da Classe** (com letra maiúscula).
2. Ele **NÃO tem tipo de retorno** (nem mesmo `void`).
3. Quando você cria um construtor customizado, o Java **destrói o construtor vazio padrão**.

**Clean Code — A Regra dos 3 Parâmetros (Uncle Bob):**
- Ideal: zero, um ou dois parâmetros.
- Limite máximo: três parâmetros.
- Acima disso o código fica ilegível.

**Exemplo ensinado em aula:**
```java
public Passageiro(String nome, String cpf) {
    this.setNome(nome);
    this.setCpf(cpf);
    this.setSaldo(0); // Todo mundo começa com zero!
}
```

**Exemplo da classe Veiculo ensinado em aula:**
```java
public class Veiculo {
    private String placa;
    private String modelo;

    public Veiculo(String placa, String modelo) {
        this.setPlaca(placa);
        this.modelo = modelo;
    }

    public String getPlaca() { return this.placa; }
    public String getModelo() { return this.modelo; }

    public void atualizarPlaca(String novaPlaca) {
        this.setPlaca(novaPlaca);
    }

    private void setPlaca(String novaPlaca) {
        if (novaPlaca != null && !novaPlaca.trim().isEmpty()) {
            this.placa = novaPlaca;
        } else {
            System.out.println("Erro de Validação: A placa informada é inválida!");
        }
    }
    // modelo é IMUTÁVEL — não existe setModelo()!
}
```

---

### AULA 05 — Associação de Objetos
**Foco:** Associação de Objetos, Composição e Clean Code

**Conceitos ensinados:**
- **Associação:** Quando uma classe "tem um" atributo que é do tipo de outra classe.
- **Passagem por Referência:** enviar um objeto inteiro para dentro de outro.
- Exemplo: Uma `Viagem` TEM UM `Passageiro` e TEM UM `Veiculo`.

**Como implementar — exemplo ensinado em aula:**
```java
public class Viagem {
    // 1. Atributos simples
    private double valor;
    private String destino;

    // 2. Atributos de ASSOCIAÇÃO (outros objetos)
    private Passageiro solicitante;
    private Veiculo veiculoUtilizado;

    // 3. CONSTRUTOR
    public Viagem(String destino, Passageiro solicitante, Veiculo veiculoUtilizado) {
        this.destino = destino;
        this.solicitante = solicitante;
        this.veiculoUtilizado = veiculoUtilizado;
    }

    // 4. Getters
    public String getDestino() { return this.destino; }
    public Passageiro getSolicitante() { return this.solicitante; }
    public Veiculo getVeiculoUtilizado() { return this.veiculoUtilizado; }

    // 5. Navegando entre objetos associados
    public void exibirResumo() {
        System.out.println("Destino: " + this.destino);
        System.out.println("Passageiro: " + this.solicitante.getNome());
        System.out.println("Veículo: " + this.veiculoUtilizado.getModelo() +
            " (Placa: " + this.veiculoUtilizado.getPlaca() + ")");
    }
}
```

**Clean Code — Intenção Clara nos nomes:**
- Se a classe é `Passageiro`, não chame a variável de `p`. Chame pelo papel: `solicitante`, `cliente`, `pagador`.
- Se a classe é `Veiculo`, não chame de `carro` ou `v`. Chame de `veiculoUtilizado` ou `veiculoDesignado`.

---

### HERANÇA — Tópico cobrado no Checkpoint 2
Use apenas o básico:
- `extends` para herdar de uma classe mãe.
- A classe filha herda atributos e métodos da mãe e adiciona os seus próprios.
- Sintaxe: `public class Caminhao extends Veiculo { ... }`
- A `Rota` referencia `Veiculo` (classe mãe) para aceitar tanto `Caminhao` quanto `Moto`.
- **Nada além disso. Sem `abstract`, sem `@Override` complexo, sem polimorfismo avançado.**

---

## ⛔ LEMBRETE FINAL ANTES DA TAREFA

**Tudo que você gerar deve ter origem direta nas aulas acima.**
Se você pensar em usar algo que não está escrito aqui, NÃO USE.
O objetivo é provar que o aluno aprendeu o conteúdo das aulas — não que sabe Java avançado.

---

## A TAREFA

### Problemas no código legado:
1. Nomes terríveis: `pl`, `cap`, `p`, `s`, `bau`, `muda`, `vai`, `c1`, `p1`.
2. Todos os atributos são `public` — sem encapsulamento.
3. Código duplicado: `caminhao` e `moto` têm `pl` e `cap` em comum — deveriam herdar de `Veiculo`.
4. Associação engessada: `Rota` só aceita `caminhao`.
5. Sem construtores: objetos nascem "em branco".
6. Capacidade negativa permitida: `c.cap = -500.0` passa sem validação.

### O Código Legado:
```java
public class caminhao {
    public String pl;
    public double cap;
    public int eixos;
}

public class moto {
    public String pl;
    public double cap;
    public boolean bau;
}

public class pacote {
    public String cod;
    public double p;
    public String s;

    public void muda(String x) {
        s = x;
    }
}

public class Rota {
    public pacote p1;
    public caminhao c1;

    public void vai() {
        System.out.println("Levando pacote " + p1.cod + " no veiculo " + c1.pl);
    }
}

public class Principal {
    public static void main(String[] args) {
        caminhao c = new caminhao();
        c.pl = "ABC1234";
        c.cap = -500.0;

        pacote pac = new pacote();
        pac.cod = "BR999";
        pac.p = 10.5;
        pac.s = "Pendente";

        Rota r = new Rota();
        r.p1 = pac;
        r.c1 = c;
        r.vai();
    }
}
```

---

## O QUE FAZER (apenas com o que foi ensinado nas aulas acima)

1. **Encapsulamento (Aula 03):** todos os atributos `private`, getters públicos, setters com validação onde necessário, sem setters em atributos imutáveis.
2. **Construtores (Aula 04):** todos os objetos devem nascer com dados obrigatórios via construtor.
3. **Herança (básico):** `Veiculo` como classe mãe, `Caminhao extends Veiculo`, `Moto extends Veiculo`.
4. **Associação (Aula 05):** `Rota` tem um `Veiculo` e um `Pacote`, acessa dados via getters.
5. **Clean Code:** nomes descritivos, comentários no estilo das aulas.

## FORMATO DA RESPOSTA

Gere nesta ordem:
1. `Veiculo.java`
2. `Caminhao.java`
3. `Moto.java`
4. `Pacote.java`
5. `Rota.java`
6. `Principal.java`

**⛔ NÃO use nada além do que está nas aulas acima. Sem Interfaces, sem Abstract, sem Generics, sem Collections. Apenas o que o Prof. Ygor Anjos ensinou.**
