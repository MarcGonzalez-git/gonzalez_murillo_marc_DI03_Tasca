package rellotge;

import java.util.EventListener;

public interface AlarmaListener extends EventListener {

    public void capturarAlarma(AlarmaEvent event);
}