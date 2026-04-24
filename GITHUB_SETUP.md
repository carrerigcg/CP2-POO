# Configurar Repositório no GitHub

## 1️⃣ Criar repositório no GitHub

1. Acesse [github.com](https://github.com)
2. Clique em **"New"** (novo repositório)
3. Configure:
   - **Repository name:** `CP2-POO`
   - **Description:** `Checkpoint 2: Refatoração FiapDelivery - OOP`
   - **Visibility:** Public
   - **README:** NÃO ativar (já temos um)
   - **Add .gitignore:** NÃO ativar (já temos um)
4. Clique em **"Create repository"**

## 2️⃣ Adicionar repositório remoto (URL do GitHub)

Depois de criar, o GitHub te mostrará a URL. Execute:

```bash
# Se usando HTTPS (mais simples)
git remote add origin https://github.com/SEU_USUARIO/CP2-POO.git

# OU se usando SSH
git remote add origin git@github.com:SEU_USUARIO/CP2-POO.git
```

Substitua `SEU_USUARIO` pelo seu usuário do GitHub.

## 3️⃣ Fazer push para GitHub

```bash
git branch -M main
git push -u origin main
```

Pronto! Seu repositório estará no GitHub.

## 4️⃣ Adicionar o Astah depois

Quando você tiver o diagrama UML exportado do Astah em PNG:

```bash
# Adicionar o diagrama
git add diagrama.png
git commit -m "docs: adiciona diagrama UML do projeto (Astah)"
git push
```

---

**Dica:** Se der erro de autenticação no GitHub, configure a chave SSH ou use token de autenticação pessoal.
