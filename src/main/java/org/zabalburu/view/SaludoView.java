package org.zabalburu.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


public class SaludoView extends JFrame{

    private JLabel lblTitulo = new JLabel("Bienvenido a la Aplicación");
    private JLabel lblUsuario = new JLabel("Usuario");
    private JTextField txtUsuario = new JTextField();
    private JLabel lblPassword = new JLabel("Contraseña");
    private JPasswordField pwdPassword = new JPasswordField();
    private JButton btnEntrar = new JButton("Entrar");
    private JButton btnSalir = new JButton("Salir");

    private JPanel pnlCentro = new JPanel(new GridLayout(2,2,0, 15));
    private JPanel pnlBotones = new JPanel(); // FlowLayout por defecto

    private Font fuenteTexto = new Font("Calibri", Font.PLAIN, 20);

    private Dimension dmVentana = new Dimension(600, 250);

    private final String USUARIO = "admin";
    private final String PASSWORD = "admin123";

    public SaludoView(){
        this.setTitle("Saludo al Usuario");
        this.setSize(dmVentana);

        // Añadir el título
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(60,179,113));
        lblTitulo.setHorizontalAlignment(JLabel.CENTER);
        lblTitulo.setFont(new Font("sansserif",Font.BOLD, 30));
        lblTitulo.setPreferredSize(new Dimension(0, 50));
        lblTitulo.setForeground(Color.WHITE);
        this.add(lblTitulo, BorderLayout.NORTH);

        // Crear el panel central
        /*
        lblUsuario.setFont(funteTexto);        
        ...
        */
        GestionFoco gf = new GestionFoco();
        txtUsuario.addFocusListener(gf);
        pwdPassword.addFocusListener(gf);
        pnlCentro.add(lblUsuario);
        pnlCentro.add(txtUsuario);
        pnlCentro.add(lblPassword);
        pnlCentro.add(pwdPassword);

        for(Component c : pnlCentro.getComponents()){
            if (c instanceof JLabel){
                c.setFont(fuenteTexto.deriveFont(Font.BOLD));
            } else {
                c.setFont(fuenteTexto);
            }
            
        }

        //pnlCentro.setBorder(new EmptyBorder(10, 30, 10, 30));
        pnlCentro.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        /*pnlCentro.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.YELLOW,5),
                BorderFactory.createEmptyBorder(10,30,10,30))
        );*/
        this.add(pnlCentro, BorderLayout.CENTER);

        // Panel sur
        btnEntrar.setFont(fuenteTexto.deriveFont(Font.BOLD));
        EntrarAction entrarAction = new EntrarAction();
        btnEntrar.addActionListener(entrarAction);
        pnlBotones.add(btnEntrar);
        btnSalir.setFont(fuenteTexto.deriveFont(Font.BOLD));
        /*btnSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                salir();
            }
           
        });*/
        btnSalir.addActionListener(e -> salir());
        pnlBotones.add(btnSalir);
        this.add(pnlBotones, BorderLayout.SOUTH);

        this.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }

            
        });

        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }
 

    protected void salir() {
        if (JOptionPane.showConfirmDialog(
            this,
            "Está seguro de abandonar la aplicación",
            "Salir",
            JOptionPane.YES_NO_OPTION) 
            == 
            JOptionPane.YES_OPTION){
            System.exit(0);
        }
        
    }


    public static void main(String[] args) {
        new SaludoView().setVisible(true);
    }

    class EntrarAction implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            // SaludoView.this --> Ventana actual
            // this --> El objeto actual de la clase EntrarAccion
            String usuario = txtUsuario.getText();
            String password = new String(pwdPassword.getPassword());
            if (usuario.isBlank()){
                JOptionPane.showMessageDialog(SaludoView.this, 
                    "El usuario es obligatorio",
                    "Falta usuario",
                    JOptionPane.WARNING_MESSAGE
                );
                txtUsuario.requestFocus();
                return;
            }
            if (password.isBlank()){
                JOptionPane.showMessageDialog(SaludoView.this, 
                    "El password es obligatorio",
                    "Falta password",
                    JOptionPane.WARNING_MESSAGE
                );
                pwdPassword.requestFocus();
                return;
            }
            if (usuario.equalsIgnoreCase(USUARIO) && 
                    password.equals(PASSWORD)){
                // Usuario válido
                JOptionPane.showMessageDialog(
                    SaludoView.this, 
                    "Bienvenido a la Aplicación!"
                );
                System.exit(0);
            } else {
                JOptionPane.showMessageDialog(SaludoView.this, 
                    "Usuario / password erróneos",
                    "Error",
                    JOptionPane.PLAIN_MESSAGE
                );
            }
        }
    
    }

    class GestionFoco implements FocusListener {

        @Override
        public void focusGained(FocusEvent e) {
            Component c = e.getComponent();
            /*
            if (e.getComponent() instanceof JTextField){
                JTextField txt = (JTextField) c;
                
            } else {
                JPasswordField pwd = (JPasswordField) c;
            }
            */
           c.setBackground(Color.YELLOW);
            
        }

        @Override
        public void focusLost(FocusEvent e) {
            e.getComponent().setBackground(Color.WHITE);
        }

    }

}


