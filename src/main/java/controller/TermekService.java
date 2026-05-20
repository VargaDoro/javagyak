package controller;

import model.Termek;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TermekService {

    // ------------------ FÁJL BEOLVASÁS ------------------

    public List<Termek> beolvas(String fajlnev) {
        List<Termek> termekek = new ArrayList<>();

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlnev));

            for (String sor : sorok) {
                String[] adatok = sor.split(" ");

                String kod = adatok[0];
                int ar = Integer.parseInt(adatok[1]);

                String leiras = adatok.length > 2 ? adatok[2] : "";
                int afa = adatok.length > 3 ? Integer.parseInt(adatok[3]) : 0;

                termekek.add(new Termek(kod, ar, leiras, afa));
            }

        } catch (IOException e) {
            throw new RuntimeException("Hiba a fájl beolvasásakor: " + fajlnev, e);
        }

        return termekek;
    }

    // ------------------ LEGDRÁGÁBB ------------------

    public Termek legdragabb(List<Termek> lista) {
        if (lista == null || lista.isEmpty()) return null;

        Termek max = lista.get(0);

        for (Termek t : lista) {
            if (t.getAr() > max.getAr()) {
                max = t;
            }
        }

        return max;
    }

    // ------------------ LEGOLCSÓBB ------------------

    public Termek legolcsobb(List<Termek> lista) {
        if (lista == null || lista.isEmpty()) return null;

        Termek min = lista.get(0);

        for (Termek t : lista) {
            if (t.getAr() < min.getAr()) {
                min = t;
            }
        }

        return min;
    }

    // ------------------ KÜLÖNBÖZŐ KÓDOK ------------------

    public Set<String> kulonbozoKodok(List<Termek> lista) {
        Set<String> kodok = new TreeSet<>();

        for (Termek t : lista) {
            kodok.add(t.getKod());
        }

        return kodok;
    }

    // ------------------ ÁTLAGÁR KÓDONKÉNT ------------------

    public Map<String, Double> atlagArKodonkent(List<Termek> lista) {

        Map<String, Double> osszeg = new HashMap<>();
        Map<String, Integer> db = new HashMap<>();

        for (Termek t : lista) {
            String kod = t.getKod();

            osszeg.put(kod, osszeg.getOrDefault(kod, 0.0) + t.getAr());
            db.put(kod, db.getOrDefault(kod, 0) + 1);
        }

        Map<String, Double> eredmeny = new TreeMap<>();

        for (String kod : osszeg.keySet()) {
            eredmeny.put(kod, osszeg.get(kod) / db.get(kod));
        }

        return eredmeny;
    }

    // ------------------ BRUTTÓ ÁRAK ------------------

    public Map<String, Double> bruttoArak(List<Termek> lista) {

        Map<String, Double> map = new HashMap<>();

        for (Termek t : lista) {
            map.put(t.getKod(), t.bruttoAr());
        }

        return map;
    }
}