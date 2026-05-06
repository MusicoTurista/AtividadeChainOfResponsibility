package main;

public class AprovadorDiretor extends Aprovador{
    public AprovadorDiretor(Aprovador superior){
        this.limite = 2000.0;
        this.setSuperior(superior);
    }
    public String getCargo() {
        return "Diretor";
    }
}