
package doe;

public class PessoaJuridica extends Usuario{
    private String cnpj;

    public PessoaJuridica(String email, String senha, String nome, String cnpj) {
        super(email, senha, nome);
        this.cnpj = cnpj;
    }
    
    
}
