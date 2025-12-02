package desafio3;

public class Cliente {

    private String nome;
    private int idade;
    private String email;

    public Cliente(String nome, int idade, String email) {
        setNome(nome);
        setIdade(idade);
        setEmail(email);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }

        if (!nome.matches("[\\p{L} ]+")) {
            throw new IllegalArgumentException("Nome inválido: somente letras e espaços são permitidos!");
        }

        this.nome = nome.trim();
    }


    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException("Cliente deve ter 18 anos ou mais!");
        }
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Email inválido!");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-3d anos | %-25s", nome, idade, email);
    }

}
