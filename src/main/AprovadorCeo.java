package main;

public class AprovadorCeo extends Aprovador{
    public AprovadorCeo(){
        this.limite = 3000.0;
    }
    public String getCargo() {
        return "CEO";
    }
}