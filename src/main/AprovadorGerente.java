package main;

public class AprovadorGerente extends Aprovador{
    public AprovadorGerente(Aprovador superior){
        this.limite = 1000.0;
        this.setSuperior(superior);
    }
    public String getCargo() {
        return "Gerente";
    }
}
