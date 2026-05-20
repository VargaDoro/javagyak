package view;

import controller.TermekService;
import model.Termek;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TermekGUI extends JFrame {

    private JButton btnLegdragabb, btnLegolcsobb, btnKodok, btnAtlag, btnBrutto;
    private DefaultListModel<String> dlm;
    private JList<String> lista;

    private TermekService service;
    private List<Termek> termekek;

    public TermekGUI() {
        formBeallitasok();
        init();

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(btnLegdragabb);
        panel.add(btnLegolcsobb);
        panel.add(btnKodok);
        panel.add(btnAtlag);
        panel.add(btnBrutto);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);

        btnLegdragabb.addActionListener(e -> legdragabb());
        btnLegolcsobb.addActionListener(e -> legolcsobb());
        btnKodok.addActionListener(e -> kodok());
        btnAtlag.addActionListener(e -> atlag());
        btnBrutto.addActionListener(e -> brutto());
    }

    private void formBeallitasok() {
        setTitle("Termékek");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int valasz = JOptionPane.showConfirmDialog(
                        TermekGUI.this,
                        "Biztos kilépsz?"
                );
                if (valasz == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        setLayout(new BorderLayout());
    }

    private void init() {

        service = new TermekService();
        termekek = service.beolvas("termekek.txt");

        btnLegdragabb = new JButton("Legdrágább");
        btnLegolcsobb = new JButton("Legolcsóbb");
        btnKodok = new JButton("Kódok");
        btnAtlag = new JButton("Átlag ár");
        btnBrutto = new JButton("Bruttó ár");

        dlm = new DefaultListModel<>();
        lista = new JList<>(dlm);
    }

    // ------------------ FUNKCIÓK ------------------

    private void legdragabb() {
        dlm.clear();
        Termek t = service.legdragabb(termekek);
        dlm.addElement(t.toString());
    }

    private void legolcsobb() {
        dlm.clear();
        Termek t = service.legolcsobb(termekek);
        dlm.addElement(t.toString());
    }

    private void kodok() {
        dlm.clear();
        Set<String> kodok = service.kulonbozoKodok(termekek);

        for (String k : kodok) {
            dlm.addElement(k);
        }
    }

    private void atlag() {
        dlm.clear();
        Map<String, Double> map = service.atlagArKodonkent(termekek);

        for (String k : map.keySet()) {
            dlm.addElement(k + " -> " + map.get(k));
        }
    }

    private void brutto() {
        dlm.clear();
        Map<String, Double> map = service.bruttoArak(termekek);

        for (String k : map.keySet()) {
            dlm.addElement(k + " -> " + map.get(k));
        }
    }
}