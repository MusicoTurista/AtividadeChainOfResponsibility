package main;

public class AprovadorCeo extends Aprovador{
    public AprovadorCeo(Aprovador superior){
        this.limite = 3000.0;
        this.setSuperior(superior);
    }
    public String getCargo() {
        return "CEO";
    }
}