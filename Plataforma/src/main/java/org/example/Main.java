package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    static Contenido multimedia;
    static ArrayList<Contenido> multimedias = new ArrayList<Contenido>();

    static void nuevaPelicula() {
        multimedia = new Pelicula("Interestelar", "Cienca ficcion", 195, "Oscar Isac");
        multimedias.add(multimedia);
        System.out.println("Película registrada.");
    }

    static void nuevaSerie() {
        multimedia = new Serie("Bluey", "Infantil", 2400, 4, 54);
        multimedias.add(multimedia);
        System.out.println("Serie registrada.");
    }

    static void nuevoPodcast() {
        multimedia = new Podcast("Clase libre", "Comedia", 120, "Esen y Carlos", 120);
        multimedias.add(multimedia);
        System.out.println("Podcast registrado.");
    }

    static void imprimirmultimedia() {
        System.out.println("\nLista de contenido multimedia");
        for (Contenido m1 : multimedias) {
            System.out.println(m1);
        }
    }

    static void reproducirTodo() {
        System.out.println("\n--- Reproduccion ---");
        for (Contenido m1 : multimedias) {
            m1.reproducir();
        }
    }

    static void mostrarTipos() {
        System.out.println("\n--- Tipos ---");
        for (Contenido m1 : multimedias) {
            System.out.println('"' + m1.getTitulo() + '"' + " es: " + m1.obtenerTipoContenido());
        }
    }

    static void mostrarTiemposTotales() {
        System.out.println("\n--- Tiempo de reproduccion ---");
        for (Contenido m1 : multimedias) {
            System.out.println('"' + m1.getTitulo() + '"' + " - Tiempo total: " + m1.obtenerTiempoTotal() + " min.");
        }
    }

    static void mostrarEpisodios() {
        System.out.println("\n--- Total de episodios ---");
        for (Contenido m1 : multimedias) {
            if (m1.numeroDeEpisodios() > 0) {
                System.out.println('"' + m1.getTitulo() + '"' + " - Episodios: " + m1.numeroDeEpisodios());
            } else {
                System.out.println('"' + m1.getTitulo() + '"' + " - No aplica (No contiene episodios).");
            }
        }
    }

    static void mostrarDatosGenerales() {
        System.out.println("\n--- Datos generales ---");
        for (Contenido m1 : multimedias) {
            System.out.println(m1.obtenerDatosGenerales());
        }
    }

    static void mostrarDatosParticulares() {
        System.out.println("\n--- Datos particulares ---");
        for (Contenido m1 : multimedias) {
            System.out.println('"' + m1.getTitulo() + '"' + " -> " + m1.obtenerDatosParticulares());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
        int op = 0;

        while (op != 4) {
            System.out.println("\n      MENÚ PRINCIPAL        ");
            System.out.println("-----------------------------------------");
            System.out.println("1. Menu de Registros (Pelicula, Serie, Podcast)");
            System.out.println("2. Catalogo de Reproduccion y Listados Generales");
            System.out.println("3. Consultas y metodos");
            System.out.println("4. Fin del programa");
            System.out.print("Seleccione una opción: ");

            try {
                op = Integer.parseInt(leer.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número valido.");
                continue;
            }

            if (op == 1) {
                System.out.println("\n--- Submenu: registros ---");
                System.out.println("1. Registrar Pelicula");
                System.out.println("2. Registrar Serie");
                System.out.println("3. Registrar Podcast");
                System.out.print("Seleccione una opción: ");
                int subOp = Integer.parseInt(leer.readLine());

                if (subOp == 1) {
                    nuevaPelicula();
                } else if (subOp == 2) {
                    nuevaSerie();
                } else if (subOp == 3) {
                    nuevoPodcast();
                } else {
                    System.out.println("Opcion no válida.");
                }

            } else if (op == 2) {
                System.out.println("\n--- reproduccion y listado ---");
                System.out.println("1. Mostrar todo el contenido registrado");
                System.out.println("2. Reproducir todo el contenido");
                System.out.print("Seleccione una opción: ");
                int subOp = Integer.parseInt(leer.readLine());

                if (subOp == 1) {
                    imprimirmultimedia();
                } else if (subOp == 2) {
                    reproducirTodo();
                } else {
                    System.out.println("Opcion no válida.");
                }

            } else if (op == 3) {
                System.out.println("\n--- Menu ---");
                System.out.println("1. Ver TIPO de contenido");
                System.out.println("2. Ver duración del contenido");
                System.out.println("3. Ver número de episodios");
                System.out.println("4. Ver datos generales");
                System.out.println("5. Ver datos particulares");
                System.out.print("Seleccione una opción: ");
                int subOp = Integer.parseInt(leer.readLine());

                if (subOp == 1) {
                    mostrarTipos();
                } else if (subOp == 2) {
                    mostrarTiemposTotales();
                } else if (subOp == 3) {
                    mostrarEpisodios();
                } else if (subOp == 4) {
                    mostrarDatosGenerales();
                } else if (subOp == 5) {
                    mostrarDatosParticulares();
                } else {
                    System.out.println("Opcion no válida.");
                }

            } else if (op == 4) {
                System.out.println("Nos vemos pronto...");
            } else {
                System.out.println("Numero no valido.");
            }

        }
    }
}