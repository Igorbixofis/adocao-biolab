import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Adocao {

    public Adocao(String nome, int idade, TipoAnimal tipo, String raca, String endereco, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.raca = raca;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    // Atributos da classe
    private String nome;
    private int idade;
    private TipoAnimal tipo;
    private String raca;     // Evite caracteres especiais como 'ç' em nomes de variáveis
    private String endereco;
    private String telefone;

    public Adocao() {}

    // --- GETTERS E SETTERS (Necessários para acessar os atributos privados) ---
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public TipoAnimal getTipo() { return tipo; }
    public void setTipo(TipoAnimal tipo) { this.tipo = tipo; }

    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}


