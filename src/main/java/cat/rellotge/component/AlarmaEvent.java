package cat.rellotge.component;

import java.util.EventObject;

public class AlarmaEvent extends EventObject {
    private static final long serialVersionUID = 1L;
    private final String missatge;

    public AlarmaEvent(RellotgeDigital origen, String missatge) {
        super(origen);
        this.missatge = missatge;
    }

    public String getMissatge() {
        return missatge;
    }
}
