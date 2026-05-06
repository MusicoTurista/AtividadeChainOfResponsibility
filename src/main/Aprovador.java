package main;

public abstract class Aprovador {
    private Aprovador superior;
    protected Double limite;

    public void setSuperior(Aprovador superior) {
        this.superior = superior;
    }

    public void setLimite(Double limite) {
        this.limite = limite;
    }

    public Aprovador getSuperior() {
        return superior;
    }

    public abstract String getCargo();

    public String aprovar(Double valor) {
        if (valor <= this.limite) {
            return getCargo();
        } else if (superior != null) {
            return superior.aprovar(valor);
        } else {
            return "Não aprovado";
        }
    }
}
