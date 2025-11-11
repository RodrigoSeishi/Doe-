
package doe;

import java.util.ArrayList;
import java.util.Calendar;

public class Pagamento {
    private ArrayList<Usuario> contaDonatario;
    private ArrayList<Campanha> camp;
    private String detalhes;
    private Calendar dataPagamento;
    private int valor;
    private boolean status;
    
    //-----------------------------
    //Get
    public String getDetalhes() {
        return detalhes;
    }
    public Calendar getDataPagamento() {
        return dataPagamento;
    }
    public int getValor() {
        return valor;
    }
    public boolean isStatus() {
        return status;
    }
    public ArrayList<Usuario> getContaDonatario() {
        return contaDonatario;
    }
    public ArrayList<Campanha> getCamp() {
        return camp;
    }
    
    //--------------------------------------
    //Set
    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }
    public void setDataPagamento(Calendar dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
    public void setContaDonatario(ArrayList<Usuario> contaDonatario) {
        this.contaDonatario = contaDonatario;
    }
    public void setCamp(ArrayList<Campanha> camp) {
        this.camp = camp;
    }
    
}
