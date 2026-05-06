package main;

public class AprovadorDiretor extends Aprovador{
    public AprovadorDiretor(){
        this.limite = 2000.0;
    }
    public String getCargo() {
        return "Diretor";
    }
}