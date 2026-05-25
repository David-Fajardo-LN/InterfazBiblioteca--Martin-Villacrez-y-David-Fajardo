/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Secundarias;
import Principal.VDevolucion;
import Principal.VPrincipal;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PGenerado extends Frame{
    public PGenerado(){
        setLayout(new BorderLayout());
        setSize(1900, 1080);
        setBackground(Color.WHITE);

        Panel pTitulo = new Panel();
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 30));
        
        Label tTitulo = new Label("PRESTAMO GENERADO CON EXITO");
        tTitulo.setFont(new Font("Arial", Font.PLAIN, 50));
        tTitulo.setForeground(Color.WHITE);
        pTitulo.add(tTitulo);
        
        Panel pMedioContenedor = new Panel();
        pMedioContenedor.setLayout(new GridBagLayout());
        pMedioContenedor.setBackground(Color.WHITE);
        
        Panel cuadroGris = new Panel();
        cuadroGris.setPreferredSize(new Dimension(1000, 350));
        cuadroGris.setBackground(Color.LIGHT_GRAY);
        cuadroGris.setLayout(new BorderLayout());

        Panel barraInfoTitulo = new Panel();
        barraInfoTitulo.setBackground(Color.BLACK);
        barraInfoTitulo.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));
        
        Label lblInfoTitulo = new Label("INFORMACION GENERAL DEL PRESTAMO");
        lblInfoTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblInfoTitulo.setForeground(Color.WHITE);
        barraInfoTitulo.add(lblInfoTitulo);
        
        cuadroGris.add(barraInfoTitulo, BorderLayout.NORTH);

        Panel contenidoGris = new Panel();
        contenidoGris.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 40));
        
        
        Label lblMensaje = new Label("El prestamo se ha procesado correctamente.");
        
        
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 18));
        lblMensaje.setForeground(Color.BLACK);
        contenidoGris.add(lblMensaje);
        
        cuadroGris.add(contenidoGris, BorderLayout.CENTER);

        
        pMedioContenedor.add(cuadroGris);
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900, 320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 50));
        
        Button bRegistrarOtro = new Button("GENERAR OTRO");
        bRegistrarOtro.setPreferredSize(new Dimension(300, 100));
        Button bSalir = new Button("SALIR");
        bSalir.setPreferredSize(new Dimension(300, 100));
        
        pInferior.add(bRegistrarOtro);
        pInferior.add(bSalir);
        

        add(pTitulo, BorderLayout.NORTH);
        add(pMedioContenedor, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);
        
        bRegistrarOtro.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            new VDevolucion();
            dispose();
            }
        });
        
        bSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                new VPrincipal();
                dispose();
            }
        });
        
        setVisible(true);
    }
    public static void main(String[] args) {
        new PGenerado();
    }
}
