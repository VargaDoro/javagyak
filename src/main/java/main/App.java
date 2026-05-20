package main;

import controller.TermekService;
import model.Termek;
import view.TermekGUI;

import javax.swing.*;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App
{

    public static void main(String[] args) {

        TermekService service = new TermekService();

        // ------------------ BEOLVASÁS ------------------

        List<Termek> termekek = service.beolvas("termekek.txt");

        System.out.println("=== BEOLVASOTT TERMÉKEK ===");
        for (Termek t : termekek) {
            System.out.println(t);
        }

        // ------------------ LEGDRÁGÁBB ------------------

        Termek legdragabb = service.legdragabb(termekek);
        System.out.println("\nLegdrágább termék: " + legdragabb);

        // ------------------ LEGOLCSÓBB ------------------

        Termek legolcsobb = service.legolcsobb(termekek);
        System.out.println("Legolcsóbb termék: " + legolcsobb);

        // ------------------ KÓDOK ------------------

        Set<String> kodok = service.kulonbozoKodok(termekek);
        System.out.println("\nKülönböző termékkódok: " + kodok);

        // ------------------ ÁTLAGÁR ------------------

        Map<String, Double> atlag = service.atlagArKodonkent(termekek);
        System.out.println("\nÁtlagár kódonként:");
        for (Map.Entry<String, Double> entry : atlag.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // ------------------ BRUTTÓ ÁRAK ------------------

        Map<String, Double> brutto = service.bruttoArak(termekek);
        System.out.println("\nBruttó árak:");
        for (Map.Entry<String, Double> entry : brutto.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        SwingUtilities.invokeLater(() -> {
            new TermekGUI().setVisible(true);
        });
    }


}
