package transporte;

public class Caminhao extends Veiculo{
    private int eixos;
    private int toneladas;
    private boolean acoplavel;

    public Caminhao() {
        super();
    }

    public int getEixos() {
        return eixos;
    }

    public void setEixos(int eixos) {
        this.eixos = eixos;
    }

    public int getToneladas() {
        return toneladas;
    }

    public void setToneladas(int toneladas) {
        this.toneladas = toneladas;
    }

    public boolean isAcoplavel() {
        return acoplavel;
    }

    public void setAcoplavel(boolean acoplavel) {
        this.acoplavel = acoplavel;
    }
    
    
}
