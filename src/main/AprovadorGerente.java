package main;

public class AprovadorGerente extends Aprovador{
    public AprovadorGerente(){
        this.limite = 1000.0;
    }
    public String getCargo() {
        return "Gerente";
    }
}
