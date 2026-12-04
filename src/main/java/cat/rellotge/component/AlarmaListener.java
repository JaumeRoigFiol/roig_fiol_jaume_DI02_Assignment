package cat.rellotge.component;

import java.util.EventListener;

@FunctionalInterface
public interface AlarmaListener extends EventListener {
    void alarmaActivada(AlarmaEvent event);
}
