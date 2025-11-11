
package doe;

import java.util.ArrayList;
import java.util.Date;

public class Campanha {
    private int idCampanha;
    private String nome;
    private String detalhes;
    private String cidade;
    private String estado;
    private Date dataPubli;
    private Date dataEnce;
    private double valorMeta;
    private ArrayList<Usuario> contaDonatario;
    
    //-----------------------------------------------
    //Get
    public int getIdCampanha() {
        return idCampanha;
    }
    public String getNome() {
        return nome;
    }
    public String getDetalhes() {
        return detalhes;
    }
    public String getCidade() {
        return cidade;
    }
    public String getEstado() {
        return estado;
    }
    public Date getDataPubli() {
        return dataPubli;
    }
    public Date getDataEnce() {
        return dataEnce;
    }
    public double getValorMeta() {
        return valorMeta;
    }
    public ArrayList<Usuario> getContaDonatario() {
        return contaDonatario;
    }
    
    //---------------------------------------------
    //Set
    public void setIdCampanha(int idCampanha) {
        this.idCampanha = idCampanha;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setDataPubli(Date dataPubli) {
        this.dataPubli = dataPubli;
    }
    public void setDataEnce(Date dataEnce) {
        this.dataEnce = dataEnce;
    }
    public void setValorMeta(double valorMeta) {
        this.valorMeta = valorMeta;
    }
    public void setContaDonatario(ArrayList<Usuario> contaDonatario) {
        this.contaDonatario = contaDonatario;
    }
    
}
