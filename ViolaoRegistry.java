import java.util.HashMap;
import java.util.Map;

public class ViolaoRegistry {
    private Map<String, Violao> prototipos = new HashMap<>();

    public ViolaoRegistry() {
        prototipos.put("Classico", new Violao("Clássico", new TipoCorda("Nylon"), "Acústico", "Suave"));
        prototipos.put("Folk", new Violao("Folk", new TipoCorda("Aço"), "Acinturado/Grande", "Encorpado"));
        prototipos.put("Flet", new Violao("Flet", new TipoCorda("Nylon"), "Fino/Elétrico", "Suave"));
        prototipos.put("Jumbo", new Violao("Jumbo", new TipoCorda("Aço"), "Largo/Arredondado", "Grave"));
        prototipos.put("7Cordas", new Violao("7 Cordas", new TipoCorda("Nylon (7)"), "Clássico", "Grave"));
        prototipos.put("12Cordas", new Violao("12 Cordas", new TipoCorda("Aço (12)"), "Clássico", "Ressonância Plena"));
        prototipos.put("Zero", new Violao("Zero", new TipoCorda("Nylon/Aço"), "Parlor (Pequeno)", "Confortável"));
        prototipos.put("DuploZero", new Violao("Duplo Zero", new TipoCorda("Nylon/Aço"), "Parlor (Médio)", "Fingerstyle"));
        prototipos.put("TriploZero", new Violao("Triplo Zero", new TipoCorda("Nylon/Aço"), "Parlor (Intermediário)", "Peculiar"));
    }

    public Violao getViolao(String chave) {
        Violao prototipo = prototipos.get(chave.trim());
        return (prototipo != null) ? prototipo.clone() : null;
    }
}