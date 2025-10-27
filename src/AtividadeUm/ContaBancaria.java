package AtividadeUm;

public class ContaBancaria {
    String Titular;
    double grana;
    
    public ContaBancaria(String Titular, double grana) {
        this.Titular = Titular;
        this.grana = grana;
    }
    
    public String pegaTitular() {
        return Titular;
    }
    
    public void botaTitular(String dono) {
        if(Titular != null && Titular.length() > 0) {
            this.Titular = dono;
        }
    }
    
    public double pegaGrana() {
        return grana;
    }
    
    public void botaGrana(double grana) {
        if(grana >= 0) {
            this.grana = grana;
        }
    }
    
    public void colocaMais(double valor) {
        if(valor > 0) {
            grana += valor;
        }
    }
    
    public void tiraGrana(double valor) {
        if(grana >= valor) {
            grana -= valor;
        } else {
            System.out.println("Ih, ficou liso!");
        }
    }
    
    public void mostraTudo() {
        System.out.println("Dono: " + Titular);
        System.out.println("Graninha: " + grana);
    }
}
