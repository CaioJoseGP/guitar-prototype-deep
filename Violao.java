public class Violao implements Cloneable {
    private String modelo;
    private TipoCorda tipoCorda;
    private String corpo;
    private String timbre;

    public Violao(String modelo, TipoCorda tipoCorda, String corpo, String timbre) {
        this.modelo = modelo;
        this.tipoCorda = tipoCorda;
        this.corpo = corpo;
        this.timbre = timbre;
    }

    public TipoCorda getTipoCorda() {
        return tipoCorda;
    }

    public void exibirInfo() {
        System.out.println("Modelo: " + modelo + " | Cordas: " + tipoCorda.getMaterial() + 
                           " | Corpo: " + corpo + " | Timbre: " + timbre);
    }

    @Override
    public Violao clone() {
        try {
            Violao clonado = (Violao) super.clone();
            clonado.tipoCorda = this.tipoCorda.clone();
            return clonado;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro ao clonar o objeto", e);
        }
    }
}