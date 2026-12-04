package cat.rellotge.component;

import java.beans.Beans;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.Timer;

public class RellotgeDigital extends JLabel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMAT_24 =
            DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);
    private static final DateTimeFormatter FORMAT_12 =
            DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

    private boolean format24Hores = true;
    private boolean alarmaActiva;
    private int horaAlarma;
    private int minutAlarma;
    private String missatgeAlarma = "Ha sonat l’alarma.";
    private transient Timer temporitzador;
    private transient LocalDateTime darrerAvis;

    public RellotgeDigital() {
        setHorizontalAlignment(CENTER);
        mostraHora(LocalDateTime.now());
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (!Beans.isDesignTime()) {
            temporitzador = new Timer(1000, e -> actualitza(LocalDateTime.now()));
            temporitzador.setInitialDelay(0);
            temporitzador.start();
        }
    }

    @Override
    public void removeNotify() {
        if (temporitzador != null) {
            temporitzador.stop();
            temporitzador = null;
        }
        super.removeNotify();
    }

    private void mostraHora(LocalDateTime ara) {
        setText(ara.format(format24Hores ? FORMAT_24 : FORMAT_12));
    }

    void actualitza(LocalDateTime ara) {
        mostraHora(ara);
        if (!alarmaActiva || ara.getHour() != horaAlarma || ara.getMinute() != minutAlarma) {
            return;
        }
        // El temporitzador passa seixanta vegades pel mateix minut.
        LocalDateTime minutActual = ara.truncatedTo(ChronoUnit.MINUTES);
        if (!minutActual.equals(darrerAvis)) {
            darrerAvis = minutActual;
            AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma);
            for (AlarmaListener listener : getAlarmaListeners()) {
                listener.alarmaActivada(event);
            }
        }
    }

    public boolean isFormat24Hores() {
        return format24Hores;
    }

    public void setFormat24Hores(boolean valor) {
        boolean anterior = format24Hores;
        format24Hores = valor;
        mostraHora(LocalDateTime.now());
        firePropertyChange("format24Hores", anterior, valor);
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean valor) {
        boolean anterior = alarmaActiva;
        alarmaActiva = valor;
        firePropertyChange("alarmaActiva", anterior, valor);
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int valor) {
        if (valor < 0 || valor > 23) {
            throw new IllegalArgumentException("L’hora ha d’estar entre 0 i 23.");
        }
        int anterior = horaAlarma;
        horaAlarma = valor;
        firePropertyChange("horaAlarma", anterior, valor);
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int valor) {
        if (valor < 0 || valor > 59) {
            throw new IllegalArgumentException("El minut ha d’estar entre 0 i 59.");
        }
        int anterior = minutAlarma;
        minutAlarma = valor;
        firePropertyChange("minutAlarma", anterior, valor);
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String valor) {
        String anterior = missatgeAlarma;
        missatgeAlarma = valor == null ? "" : valor;
        firePropertyChange("missatgeAlarma", anterior, missatgeAlarma);
    }

    public void addAlarmaListener(AlarmaListener listener) {
        listenerList.add(AlarmaListener.class, listener);
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listenerList.remove(AlarmaListener.class, listener);
    }

    public AlarmaListener[] getAlarmaListeners() {
        return listenerList.getListeners(AlarmaListener.class);
    }
}
