
package doe;

import java.util.ArrayList;

public class Usuario {
    private int idUsuario;
    private String email;
    private String senha;
    private String nome;
    private String endereco;
    private String bairro;
    private String estado;
    private String cep;
    private ArrayList<Campanha> campanhas;
        
    
    public Usuario(String email, String senha, String nome){
        this.email = email;
        this.senha = senha;
        this.nome = nome;
    }
    //---------------------------
    //Get
    public String getEmail() {
        return email;
    }
    public String getSenha() {
        return senha;
    }
    public String getNome() {
        return nome;
    }
    public String getEndereco() {
        return endereco;
    }
    public String getBairro() {
        return bairro;
    }
    public String getEstado() {
        return estado;
    }
    public String getCep() {
        return cep;
    }
    
    //-----------------------------
    //Set
    public void setEmail(String email) {
        this.email = email;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setCep(String cep) {
        this.cep = cep;
    }
    
}
