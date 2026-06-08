public class TipoCorda implements Cloneable {
    private String material;

    public TipoCorda(String material) {
        this.material = material;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    @Override
    protected TipoCorda clone() {
        try {
            return (TipoCorda) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro ao clonar o objeto", e);
        }
    }
}