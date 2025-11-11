
package doe;

public class PessoaFisica extends Usuario{
    private String cpf;

    public PessoaFisica(String email, String senha, String nome, String cnpj) {
        super(email, senha, nome);
        this.cpf = cpf;
    }
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
