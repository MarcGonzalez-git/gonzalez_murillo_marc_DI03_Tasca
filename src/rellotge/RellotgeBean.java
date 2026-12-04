package rellotge;

import java.io.Serializable;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.Timer;

public class RellotgeBean extends JLabel implements Serializable, ActionListener {

    private boolean format24H = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatgeAlarma = "Alarma";
    
    private Timer t;
    
    private AlarmaListener receptor;
    
    private boolean alarmaLlançada = false;
    
    public RellotgeBean() {
        t = new Timer(1000, this);
        actualitzarHora();
        t.start();
    }

    public boolean isFormat24H() {
        return format24H;
    }

    public void setFormat24H(boolean format24H) {
        this.format24H = format24H;
        actualitzarHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("L'hora ha d'estar entre 0 i 23");
        }
        
        this.horaAlarma = horaAlarma;
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma < 0 || minutAlarma > 59) {
            throw new IllegalArgumentException("El minut ha d'estar entre 0 i 59");
        }
        
        this.minutAlarma = minutAlarma;
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma;
    }
    
    private void actualitzarHora() {
        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter format;

        if (format24H) {
            format = DateTimeFormatter.ofPattern("HH:mm:ss");
        } else {
            format = DateTimeFormatter.ofPattern("hh:mm:ss a");
        }

        setText(horaActual.format(format));
        repaint();
    }
    
    public void addAlarmaListener(AlarmaListener receptor) {
        this.receptor = receptor;
    }

    public void removeAlarmaListener(AlarmaListener receptor) {
        if (this.receptor == receptor) {
            this.receptor = null;
        }
    }
    
    private void llançarAlarma() {
        if (receptor != null) {
            receptor.capturarAlarma(new AlarmaEvent(this));
        }
    }
    
    private void comprovarAlarma() {
        LocalTime horaActual = LocalTime.now();

        if (alarmaActiva && horaActual.getHour() == horaAlarma && horaActual.getMinute() == minutAlarma) {

            if (!alarmaLlançada) {
                alarmaLlançada = true;
                llançarAlarma();
            }

        } else {
            alarmaLlançada = false;
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        actualitzarHora();
        comprovarAlarma();
    }
    
}