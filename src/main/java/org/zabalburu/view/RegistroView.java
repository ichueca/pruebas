package org.zabalburu.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRootPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;

import org.zabalburu.controller.UsuarioController;
import org.zabalburu.dao.DepartamentoDAO;
import org.zabalburu.dao.UsuarioDAO;
import org.zabalburu.domain.Departamento;

public class RegistroView extends JFrame{

    Dimension dmVentana = new Dimension(400, 300);

    private JLabel lblTitulo = new JLabel("Formulario de Registro");

    private JLabel lblNombre = new JLabel("Nombre");
    private JTextField txtNombre = new JTextField();
    private JLabel lblPassword1 = new JLabel("Password");
    private JPasswordField pwdPassword1 = new JPasswordField();
    private JLabel lblPassword2 = new JLabel("Repita Password");
    private JPasswordField pwdPassword2 = new JPasswordField();
    private JLabel lblFecha = new JLabel("Fecha");
    private JFormattedTextField ftxFecha = new JFormattedTextField(
        new SimpleDateFormat("dd/MM/yyyy")); // 12/03/2026
    private JLabel lblSueldo = new JLabel("Sueldo");
    private JFormattedTextField ftxSueldo = new JFormattedTextField(
        NumberFormat.getInstance()
        ); // 12.345,678
    private JLabel lblDepartamento = new JLabel("Departamento");
    private JComboBox<Departamento> cbxDepartamento = new JComboBox<>();

    private JButton btnRegistrar = new JButton("Registrar");
    private JButton btnSalir = new JButton("Salir");

    private JPanel pnlTitulo = new JPanel();
    private JPanel pnlDatos = new JPanel(new GridLayout(6,2,0,5));
    private JPanel pnlRegistro = new JPanel(new FlowLayout(FlowLayout.RIGHT));

    private Font fuenteTexto = new Font("Arial",Font.PLAIN, 14);
    private Color colorFondo = new Color(169, 180, 235);

    private UsuarioController controlador;

    public RegistroView(UsuarioController controlador){
        this.controlador = controlador;
        this.setSize(dmVentana);
        this.setTitle("Regístrese");

        // Título
        lblTitulo.setFont(fuenteTexto.deriveFont(24f));
        pnlTitulo.add(lblTitulo);

        // Datos
        pnlDatos.add(lblNombre);
        pnlDatos.add(txtNombre);
        pnlDatos.add(lblDepartamento);
        pnlDatos.add(cbxDepartamento);
        pnlDatos.add(lblFecha);
        ftxFecha.setValue(new Date());
        pnlDatos.add(ftxFecha);
        pnlDatos.add(lblSueldo);
        ftxSueldo.setValue(0);
        pnlDatos.add(ftxSueldo);
        pnlDatos.add(lblDepartamento);
        pnlDatos.add(cbxDepartamento);
        pnlDatos.add(lblPassword1);
        pnlDatos.add(pwdPassword1);
        pnlDatos.add(lblPassword2);
        pnlDatos.add(pwdPassword2);
        pnlDatos.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // Cambiar la fuente de todos los componentes del panel de datos
        for(Component c : pnlDatos.getComponents()){
            c.setFont(fuenteTexto);
        }

        // Registro
        pnlRegistro.add(btnRegistrar);
        pnlRegistro.add(btnSalir);
        for(Component c : pnlRegistro.getComponents()){
            c.setFont(fuenteTexto.deriveFont(Font.BOLD,16F));
        }


        // Ventana
        pnlTitulo.setOpaque(true);
        pnlTitulo.setBackground(colorFondo);
        this.add(pnlTitulo, BorderLayout.NORTH);
        pnlDatos.setOpaque(true);
        pnlDatos.setBackground(colorFondo);
        this.add(pnlDatos, BorderLayout.CENTER);
        pnlRegistro.setOpaque(true);
        pnlRegistro.setBackground(colorFondo);
        this.add(pnlRegistro, BorderLayout.SOUTH);
        
        inicializarDepartamentos(); // Carga los departamentos en el ComboBox

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void inicializarDepartamentos() {
        for(Departamento departamento : controlador.getDepartamentos()){
            cbxDepartamento.addItem(departamento);
        }
    }


}
