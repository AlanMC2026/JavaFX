/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alann
 */
package com.alan.grafologia;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.*;

/**
 * Aplicación de escritorio con pantalla de inicio y navegación hacia:
 * - Estructuras Lineales (Pila y Cola)
 * - Árboles (Árbol Binario de Búsqueda - BST)
 * - Grafos (BFS y ruta más corta)
 * - Ordenamiento y Búsqueda (QuickSort y Búsqueda Binaria)
 */
public class AplicacionEstructurasFX extends Application {

    private BorderPane root;
    private NodoBST raizBST = null;

    @Override
    public void start(Stage stage) {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F6F9;");

        root.setLeft(crearMenuLateral());
        root.setCenter(crearPantallaInicio());

        Scene scene = new Scene(root, 1020, 640);
        stage.setTitle("ITESS - Estructuras de Datos y Algoritmos (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearMenuLateral() {
        VBox menu = new VBox(12);
        menu.setPadding(new Insets(20));
        menu.setPrefWidth(230);
        menu.setStyle("-fx-background-color: #1B365D;");

        Label lblTitulo = new Label("ESTRUCTURAS FX");
        lblTitulo.setTextFill(Color.WHITE);
        lblTitulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 17));

        Label lblSub = new Label("ITESS | Ing. en TICS");
        lblSub.setTextFill(Color.web("#90CDF4"));
        lblSub.setFont(Font.font("Segoe UI", 12));

        Button btnInicio = crearBotonMenu("Pantalla de Inicio");
        Button btnLineales = crearBotonMenu("Estructuras Lineales");
        Button btnArboles = crearBotonMenu("Árboles (BST)");
        Button btnGrafos = crearBotonMenu("Grafos y Rutas");
        Button btnOrden = crearBotonMenu("Ordenamiento y Búsqueda");

        btnInicio.setOnAction(e -> root.setCenter(crearPantallaInicio()));
        btnLineales.setOnAction(e -> root.setCenter(crearVistaLineales()));
        btnArboles.setOnAction(e -> root.setCenter(crearVistaArboles()));
        btnGrafos.setOnAction(e -> root.setCenter(crearVistaGrafos()));
        btnOrden.setOnAction(e -> root.setCenter(crearVistaOrdenamiento()));

        menu.getChildren().addAll(
                lblTitulo, lblSub, new Separator(),
                btnInicio, btnLineales, btnArboles, btnGrafos, btnOrden
        );
        return menu;
    }

    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(10, 14, 10, 14));
        String normal = "-fx-background-color: #2C5282; -fx-text-fill: white; -fx-font-size: 13px; -fx-background-radius: 6;";
        String hover = "-fx-background-color: #3182CE; -fx-text-fill: white; -fx-font-size: 13px; -fx-background-radius: 6;";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(normal));
        return btn;
    }

    // =========================================================
    // PANTALLA DE INICIO
    // =========================================================
    private VBox crearPantallaInicio() {
        VBox box = new VBox(20);
        box.setPadding(new Insets(35));

        Label titulo = new Label("Sistema Integrador de Estructuras de Datos");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        titulo.setTextFill(Color.web("#1B365D"));

        Label desc = new Label("Elige un módulo para probar su funcionamiento:");
        desc.setFont(Font.font("Segoe UI", 14));
        desc.setTextFill(Color.web("#4A5568"));

        GridPane grid = new GridPane();
        grid.setHgap(18);
        grid.setVgap(18);

        grid.add(crearTarjeta("Estructuras Lineales", "Pila (LIFO) y Cola (FIFO) con operaciones básicas.",
                () -> root.setCenter(crearVistaLineales())), 0, 0);
        grid.add(crearTarjeta("Árboles (BST)", "Inserción gráfica y recorridos Inorden, Preorden y Postorden.",
                () -> root.setCenter(crearVistaArboles())), 1, 0);
        grid.add(crearTarjeta("Grafos y Rutas", "Recorrido BFS y cálculo de ruta más corta.",
                () -> root.setCenter(crearVistaGrafos())), 0, 1);
        grid.add(crearTarjeta("Ordenamiento y Búsqueda", "Ordenamiento de arreglos y búsqueda binaria con tiempo.",
                () -> root.setCenter(crearVistaOrdenamiento())), 1, 1);

        box.getChildren().addAll(titulo, desc, grid);
        return box;
    }

    private VBox crearTarjeta(String titulo, String texto, Runnable accion) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefSize(350, 140);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-border-color: #CBD5E0; -fx-border-radius: 8;");

        Label lblT = new Label(titulo);
        lblT.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lblT.setTextFill(Color.web("#2C5282"));

        Label lblD = new Label(texto);
        lblD.setWrapText(true);
        lblD.setTextFill(Color.web("#4A5568"));

        Button btn = new Button("Abrir módulo →");
        btn.setStyle("-fx-background-color: #1B365D; -fx-text-fill: white; -fx-background-radius: 5;");
        btn.setOnAction(e -> accion.run());

        card.getChildren().addAll(lblT, lblD, btn);
        return card;
    }

    // =========================================================
    // MÓDULO 1: ESTRUCTURAS LINEALES
    // =========================================================
    private VBox crearVistaLineales() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));

        Label titulo = new Label("Estructuras Lineales: Pila (LIFO) y Cola (FIFO)");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titulo.setTextFill(Color.web("#1B365D"));

        Stack<String> pila = new Stack<>();
        Queue<String> cola = new LinkedList<>();

        TextField txtDato = new TextField();
        txtDato.setPromptText("Escribe un elemento...");
        txtDato.setPrefWidth(220);

        Button btnPush = new Button("Push Pila");
        Button btnPop = new Button("Pop Pila");
        Button btnEnqueue = new Button("Enqueue Cola");
        Button btnDequeue = new Button("Dequeue Cola");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefHeight(320);
        salida.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px;");

        Runnable refrescar = () -> salida.setText(
                "PILA (LIFO): " + pila + "\n" +
                "COLA (FIFO): " + cola + "\n"
        );

        btnPush.setOnAction(e -> {
            if (!txtDato.getText().isBlank()) {
                pila.push(txtDato.getText().trim());
                txtDato.clear();
                refrescar.run();
            }
        });
        btnPop.setOnAction(e -> {
            if (!pila.isEmpty()) pila.pop();
            refrescar.run();
        });
        btnEnqueue.setOnAction(e -> {
            if (!txtDato.getText().isBlank()) {
                cola.offer(txtDato.getText().trim());
                txtDato.clear();
                refrescar.run();
            }
        });
        btnDequeue.setOnAction(e -> {
            if (!cola.isEmpty()) cola.poll();
            refrescar.run();
        });

        refrescar.run();
        HBox bar = new HBox(10, txtDato, btnPush, btnPop, btnEnqueue, btnDequeue);
        box.getChildren().addAll(titulo, bar, salida);
        return box;
    }

    // =========================================================
    // MÓDULO 2: ÁRBOLES (BST)
    // =========================================================
    static class NodoBST {
        int valor;
        NodoBST izq, der;
        NodoBST(int valor) { this.valor = valor; }
    }

    private VBox crearVistaArboles() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));

        Label titulo = new Label("Árbol Binario de Búsqueda (BST)");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titulo.setTextFill(Color.web("#1B365D"));

        TextField txtNum = new TextField();
        txtNum.setPromptText("Número entero...");
        Button btnInsertar = new Button("Insertar");
        Button btnLimpiar = new Button("Limpiar");

        Canvas canvas = new Canvas(720, 250);
        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefHeight(110);

        Runnable dibujar = () -> {
            GraphicsContext gc = canvas.getGraphicsContext2D();
            gc.setFill(Color.WHITE);
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            dibujarNodo(gc, raizBST, canvas.getWidth() / 2, 30, 160);

            List<Integer> in = new ArrayList<>(), pre = new ArrayList<>(), post = new ArrayList<>();
            inorden(raizBST, in);
            preorden(raizBST, pre);
            postorden(raizBST, post);

            salida.setText(
                    "Inorden:  " + in + "\n" +
                    "Preorden: " + pre + "\n" +
                    "Postorden:" + post
            );
        };

        btnInsertar.setOnAction(e -> {
            try {
                int v = Integer.parseInt(txtNum.getText().trim());
                raizBST = insertarBST(raizBST, v);
                txtNum.clear();
                dibujar.run();
            } catch (NumberFormatException ignored) {}
        });

        btnLimpiar.setOnAction(e -> {
            raizBST = null;
            dibujar.run();
        });

        if (raizBST == null) {
            for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
                raizBST = insertarBST(raizBST, v);
            }
        }
        dibujar.run();

        HBox bar = new HBox(10, txtNum, btnInsertar, btnLimpiar);
        box.getChildren().addAll(titulo, bar, canvas, salida);
        return box;
    }

    private NodoBST insertarBST(NodoBST nodo, int val) {
        if (nodo == null) return new NodoBST(val);
        if (val < nodo.valor) nodo.izq = insertarBST(nodo.izq, val);
        else if (val > nodo.valor) nodo.der = insertarBST(nodo.der, val);
        return nodo;
    }

    private void dibujarNodo(GraphicsContext gc, NodoBST nodo, double x, double y, double sep) {
        if (nodo == null) return;
        gc.setStroke(Color.web("#718096"));
        if (nodo.izq != null) {
            gc.strokeLine(x, y, x - sep, y + 55);
            dibujarNodo(gc, nodo.izq, x - sep, y + 55, sep / 1.8);
        }
        if (nodo.der != null) {
            gc.strokeLine(x, y, x + sep, y + 55);
            dibujarNodo(gc, nodo.der, x + sep, y + 55, sep / 1.8);
        }
        gc.setFill(Color.web("#2C5282"));
        gc.fillOval(x - 16, y - 16, 32, 32);
        gc.setFill(Color.WHITE);
        gc.fillText(String.valueOf(nodo.valor), x - 8, y + 4);
    }

    private void inorden(NodoBST n, List<Integer> out) {
        if (n == null) return;
        inorden(n.izq, out); out.add(n.valor); inorden(n.der, out);
    }

    private void preorden(NodoBST n, List<Integer> out) {
        if (n == null) return;
        out.add(n.valor); preorden(n.izq, out); preorden(n.der, out);
    }

    private void postorden(NodoBST n, List<Integer> out) {
        if (n == null) return;
        postorden(n.izq, out); postorden(n.der, out); out.add(n.valor);
    }

    // =========================================================
    // MÓDULO 3: GRAFOS
    // =========================================================
    private VBox crearVistaGrafos() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));

        Label titulo = new Label("Grafos: Recorrido BFS y Ruta Más Corta");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titulo.setTextFill(Color.web("#1B365D"));

        Map<String, List<String>> grafo = new LinkedHashMap<>();
        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D", "E"));
        grafo.put("C", Arrays.asList("A", "F"));
        grafo.put("D", Arrays.asList("B"));
        grafo.put("E", Arrays.asList("B", "F"));
        grafo.put("F", Arrays.asList("C", "E"));

        ComboBox<String> cbInicio = new ComboBox<>();
        cbInicio.getItems().addAll(grafo.keySet());
        cbInicio.setValue("A");

        ComboBox<String> cbFin = new ComboBox<>();
        cbFin.getItems().addAll(grafo.keySet());
        cbFin.setValue("F");

        Button btnCalcular = new Button("Calcular");
        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefHeight(300);

        btnCalcular.setOnAction(e -> {
            String ini = cbInicio.getValue();
            String fin = cbFin.getValue();
            salida.setText(
                    "Grafo (Adyacencia): " + grafo + "\n" +
                    "Recorrido BFS desde " + ini + ": " + bfs(grafo, ini) + "\n" +
                    "Ruta más corta (" + ini + " -> " + fin + "): " + rutaCorta(grafo, ini, fin)
            );
        });

        btnCalcular.fire();
        HBox bar = new HBox(10, new Label("Origen:"), cbInicio, new Label("Destino:"), cbFin, btnCalcular);
        bar.setAlignment(Pos.CENTER_LEFT);
        box.getChildren().addAll(titulo, bar, salida);
        return box;
    }

    private List<String> bfs(Map<String, List<String>> g, String inicio) {
        List<String> visitados = new ArrayList<>();
        Queue<String> cola = new LinkedList<>();
        visitados.add(inicio);
        cola.offer(inicio);
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            for (String vec : g.getOrDefault(actual, Collections.emptyList())) {
                if (!visitados.contains(vec)) {
                    visitados.add(vec);
                    cola.offer(vec);
                }
            }
        }
        return visitados;
    }

    private List<String> rutaCorta(Map<String, List<String>> g, String inicio, String fin) {
        Map<String, String> padre = new HashMap<>();
        Queue<String> cola = new LinkedList<>();
        cola.offer(inicio);
        padre.put(inicio, null);
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            if (actual.equals(fin)) break;
            for (String vec : g.getOrDefault(actual, Collections.emptyList())) {
                if (!padre.containsKey(vec)) {
                    padre.put(vec, actual);
                    cola.offer(vec);
                }
            }
        }
        LinkedList<String> camino = new LinkedList<>();
        for (String at = fin; at != null; at = padre.get(at)) camino.addFirst(at);
        return camino;
    }

    // =========================================================
    // MÓDULO 4: ORDENAMIENTO Y BÚSQUEDA
    // =========================================================
    private VBox crearVistaOrdenamiento() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));

        Label titulo = new Label("Ordenamiento y Búsqueda Binaria");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titulo.setTextFill(Color.web("#1B365D"));

        TextField txtArr = new TextField("34, 7, 23, 32, 5, 62, 19, 11");
        txtArr.setPrefWidth(300);

        TextField txtBuscar = new TextField("23");
        txtBuscar.setPrefWidth(80);

        Button btnRun = new Button("Ordenar y Buscar");
        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefHeight(300);

        btnRun.setOnAction(e -> {
            try {
                String[] partes = txtArr.getText().split(",");
                int[] nums = new int[partes.length];
                for (int i = 0; i < partes.length; i++) {
                    nums[i] = Integer.parseInt(partes[i].trim());
                }
                int clave = Integer.parseInt(txtBuscar.getText().trim());

                long t0 = System.nanoTime();
                Arrays.sort(nums);
                long t1 = System.nanoTime();

                int pos = Arrays.binarySearch(nums, clave);

                salida.setText(
                        "Arreglo ordenado: " + Arrays.toString(nums) + "\n" +
                        "Tiempo de ordenamiento: " + (t1 - t0) + " ns\n" +
                        "Búsqueda binaria de [" + clave + "]: " +
                        (pos >= 0 ? "Encontrado en índice " + pos : "No encontrado")
                );
            } catch (Exception ex) {
                salida.setText("Ingresa números enteros separados por comas.");
            }
        });

        btnRun.fire();
        HBox bar = new HBox(10, new Label("Arreglo:"), txtArr, new Label("Buscar:"), txtBuscar, btnRun);
        bar.setAlignment(Pos.CENTER_LEFT);
        box.getChildren().addAll(titulo, bar, salida);
        return box;
    }
}