package com.pao.proiect.catalog;

import com.pao.proiect.catalog.domain.*;
import com.pao.proiect.catalog.service.*;

import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static String read(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    private static int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Valoare invalida!");
            }
        }
    }

    public static void main(String[] args) {

        StudentService ss = StudentService.getInstance();
        MaterieService ms = MaterieService.getInstance();
        CatalogService cs = CatalogService.getInstance();
        GrupaService gs = GrupaService.getInstance();

        boolean run = true;

        while (run) {

            System.out.println("\n===== CATALOG =====");
            System.out.println("1. Adauga student");
            System.out.println("2. Adauga materie");
            System.out.println("3. Inscrie student la materie");
            System.out.println("4. Adauga nota");
            System.out.println("5. Adauga absenta");
            System.out.println("6. Afiseaza studenti");
            System.out.println("7. Cauta student dupa nume");
            System.out.println("8. Sorteaza studenti dupa medie");
            System.out.println("9. Top 3 studenti");
            System.out.println("10. Afiseaza materii");
            System.out.println("11. Adauga profesor");
            System.out.println("12. Creeaza grupa");
            System.out.println("13. Adauga student existent in grupa");
            System.out.println("14. Afiseaza grupe");
            System.out.println("15. Afiseaza profesori");
            System.out.println("0. Exit");

            int opt = readInt("Alege: ");

            try {
                switch (opt) {

                    case 1: {
                        String id = read("ID: ");
                        String nume = read("Nume: ");
                        ss.adauga(new Student(id, nume));
                        System.out.println("✔ Student adaugat");
                        break;
                    }

                    case 2: {
                        String id = read("ID materie: ");
                        String nume = read("Nume materie: ");
                        ms.adauga(new Materie(id, nume));
                        System.out.println("✔ Materie adaugata");
                        break;
                    }

                    case 3: {
                        String id = read("ID student: ");
                        String numeMat = read("Nume materie: ");

                        Student s = ss.getById(id);
                        Materie m = ms.getByNume(numeMat);

                        cs.inscrie(s, m);

                        System.out.println("✔ Inscris cu succes");
                        break;
                    }

                    case 4: {
                        String id = read("ID student: ");
                        String numeMat = read("Materie: ");
                        int val = readInt("Nota: ");
                        String tip = read("Tip evaluare: ");

                        Student s = ss.getById(id);
                        Materie m = ms.getByNume(numeMat);

                        cs.adaugaNota(s, m, val, new Evaluare(tip));

                        System.out.println("✔ Nota adaugata");
                        break;
                    }

                    case 5: {
                        String id = read("ID student: ");
                        String numeMat = read("Materie: ");
                        boolean motivata = readInt("Motivata? (1/0): ") == 1;

                        Student s = ss.getById(id);
                        Materie m = ms.getByNume(numeMat);

                        cs.adaugaAbsenta(s, m, motivata);

                        System.out.println("✔ Absenta adaugata");
                        break;
                    }

                    case 6: {
                        ss.getAll().forEach(System.out::println);
                        break;
                    }

                    case 7: {
                        String nume = read("Cauta nume: ");
                        ss.cautaDupaNume(nume).forEach(System.out::println);
                        break;
                    }

                    case 8: {
                        ss.sortatiDupaMedie().forEach(System.out::println);
                        break;
                    }

                    case 9: {
                        ss.top(3).forEach(System.out::println);
                        break;
                    }

                    case 10: {
                        ms.getAll().forEach(System.out::println);
                        break;
                    }

                    case 11: {
                        String id = read("ID profesor: ");
                        String nume = read("Nume profesor: ");

                        Profesor p = new Profesor(id, nume);
                        System.out.println("✔ Profesor creat");

                        String numeMat = read("La ce materie il atribui?: ");
                        Materie m = ms.getByNume(numeMat);

                        m.adaugaProfesor(p);

                        System.out.println("✔ Profesor atribuit materiei");
                        break;
                    }

                    case 12: {
                        String numeGrupa = read("Nume grupa: ");
                        gs.adauga(new Grupa(numeGrupa));
                        System.out.println("✔ Grupa creata");
                        break;
                    }

                    case 13: {
                        String numeGrupa = read("Nume grupa: ");
                        String id = read("ID student: ");

                        Grupa g = gs.getByNume(numeGrupa);
                        Student s = ss.getById(id);

                        g.adaugaStudent(s);

                        System.out.println("✔ Student adaugat in grupa");
                        break;
                    }
                    case 14: {
                        for (Grupa g : gs.getAll()) {
                            System.out.println(g);
                            g.getStudenti().forEach(s -> System.out.println("  - " + s));
                        }
                        break;
                    }
                    case 15: {

                        Map<String, List<String>> map = new HashMap<>();

                        for (Materie m : ms.getAll()) {

                            if (!m.getProfesori().isEmpty()) {

                                for (Profesor p : m.getProfesori()) {

                                    String numeProf = p.getNume();

                                    map.putIfAbsent(numeProf, new ArrayList<>());
                                    map.get(numeProf).add(m.getNume());
                                }
                            }
                        }

                        if (map.isEmpty()) {
                            System.out.println("Nu exista profesori.");
                        } else {
                            for (String prof : map.keySet()) {
                                System.out.println("Profesor: " + prof);
                                for (String mat : map.get(prof)) {
                                    System.out.println("  - " + mat);
                                }
                            }
                        }

                        break;
                    }
                    case 0:
                        run = false;
                        break;

                    default:
                        System.out.println("Optiune invalida");
                }

            } catch (RuntimeException e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }

        sc.close();
    }
}