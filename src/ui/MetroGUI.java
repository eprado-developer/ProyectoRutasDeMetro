package ui;

import modelo.Estacion;
import modelo.RutaResult;
import servicio.ServicioMetro;
import servicio.StationNotFoundException;
import estructuras.ListaDoblementeEnlazadas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MetroGUI extends JFrame {
    private ServicioMetro service;
    private JTable stationsTable;
    private DefaultTableModel tableModel;
    private JTextArea routeArea;
    private JTextField txtOrigen, txtDestino;

    public MetroGUI(ServicioMetro service) {
        this.service = service;
        initComponents();
        loadStationsData();
        setVisible(true);
    }

    private void initComponents() {
        setTitle("Sistema de Metro - Interfaz Gráfica");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"Estaciones registradas"}, 0);
        stationsTable = new JTable(tableModel);
        JScrollPane scrollTable = new JScrollPane(stationsTable);
        scrollTable.setPreferredSize(new Dimension(200, 0));
        add(scrollTable, BorderLayout.WEST);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Calcular ruta"));
        inputPanel.add(new JLabel("Origen:"));
        txtOrigen = new JTextField();
        inputPanel.add(txtOrigen);
        inputPanel.add(new JLabel("Destino:"));
        txtDestino = new JTextField();
        inputPanel.add(txtDestino);
        JButton btnCalcular = new JButton("Calcular ruta más corta");
        inputPanel.add(btnCalcular);
        add(inputPanel, BorderLayout.NORTH);

        routeArea = new JTextArea(10, 40);
        routeArea.setEditable(false);
        routeArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollRoute = new JScrollPane(routeArea);
        scrollRoute.setBorder(BorderFactory.createTitledBorder("Resultado de la ruta"));
        add(scrollRoute, BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> calcularRuta());

        pack();
        setLocationRelativeTo(null);
    }

    private void calcularRuta() {
        String origenNom = txtOrigen.getText().trim();
        String destinoNom = txtDestino.getText().trim();
        if (origenNom.isEmpty() || destinoNom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese origen y destino", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Estacion origen = service.buscarEstacionPorNombre(origenNom);
        Estacion destino = service.buscarEstacionPorNombre(destinoNom);
        if (origen == null || destino == null) {
            JOptionPane.showMessageDialog(this, "Una o ambas estaciones no existen", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            RutaResult ruta = service.calcularRuta(origen, destino);
            routeArea.setText(ruta.toString());
        } catch (StationNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ruta no encontrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadStationsData() {
        tableModel.setRowCount(0);
        ListaDoblementeEnlazadas<Estacion> estaciones = service.listarEstaciones();
        for (int i = 0; i < estaciones.size(); i++) {
            tableModel.addRow(new Object[]{estaciones.get(i).getNombre()});
        }
    }
}