package cat.rellotge.demo;

import cat.rellotge.component.RellotgeDigital;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.ParseException;
import java.time.LocalTime;
import java.util.Locale;
import javax.swing.*;

public class FormulariProva extends JFrame {
    private final RellotgeDigital rellotge = new RellotgeDigital();
    private final JSpinner hora;
    private final JSpinner minut;
    private final JCheckBox activa = new JCheckBox("Activar l’alarma", true);
    private final JTextField missatge = new JTextField("És l’hora!", 18);
    private final JLabel estat = new JLabel("Alarma desactivada");

    public FormulariProva() {
        super("Rellotge digital");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        LocalTime seguent = LocalTime.now().plusMinutes(1);
        hora = selector(seguent.getHour(), 23);
        minut = selector(seguent.getMinute(), 59);
        rellotge.setFont(new Font(Font.MONOSPACED, Font.BOLD, 38));
        rellotge.addAlarmaListener(e -> JOptionPane.showMessageDialog(
                this, e.getMissatge(), "Alarma", JOptionPane.INFORMATION_MESSAGE));

        JCheckBox format = new JCheckBox("Format de 24 hores", true);
        format.addActionListener(e -> rellotge.setFormat24Hores(format.isSelected()));
        JPanel opcions = new JPanel(new GridLayout(0, 2, 8, 8));
        opcions.add(format);
        opcions.add(activa);
        afegeixCamp(opcions, "Hora (0–23)", hora);
        afegeixCamp(opcions, "Minut (0–59)", minut);
        afegeixCamp(opcions, "Missatge", missatge);
        JButton aplica = new JButton("Aplica l’alarma");
        aplica.addActionListener(e -> aplicaAlarma());
        opcions.add(aplica);
        opcions.add(estat);

        JPanel contingut = new JPanel(new BorderLayout(0, 12));
        contingut.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contingut.add(rellotge, BorderLayout.NORTH);
        contingut.add(opcions, BorderLayout.CENTER);
        setContentPane(contingut);
        getRootPane().setDefaultButton(aplica);
        pack();
        setLocationRelativeTo(null);
    }

    private static void afegeixCamp(JPanel panell, String text, JComponent camp) {
        JLabel etiqueta = new JLabel(text);
        etiqueta.setLabelFor(camp);
        panell.add(etiqueta);
        panell.add(camp);
    }

    private static JSpinner selector(int valor, int maxim) {
        JSpinner selector = new JSpinner(new SpinnerNumberModel(valor, 0, maxim, 1));
        selector.setEditor(new JSpinner.NumberEditor(selector, "00"));
        return selector;
    }

    private void aplicaAlarma() {
        try {
            hora.commitEdit();
            minut.commitEdit();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Revisa l’hora i el minut.");
            return;
        }
        rellotge.setHoraAlarma((int) hora.getValue());
        rellotge.setMinutAlarma((int) minut.getValue());
        rellotge.setMissatgeAlarma(missatge.getText());
        rellotge.setAlarmaActiva(activa.isSelected());
        estat.setText(activa.isSelected()
                ? String.format(Locale.ROOT, "Alarma a les %02d:%02d", hora.getValue(), minut.getValue())
                : "Alarma desactivada");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormulariProva().setVisible(true));
    }
}
