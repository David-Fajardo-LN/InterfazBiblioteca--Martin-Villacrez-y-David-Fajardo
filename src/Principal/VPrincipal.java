/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import Principal.VDevolucion;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;



/**
 *
 * @author User
 */
public class VPrincipal extends Frame{

    public VPrincipal (){
        setLayout(new BorderLayout());
        setSize(1900, 1080);
        setBackground(Color.WHITE);
        
        Panel pTitulo = new Panel();
        pTitulo.setBounds(0, 0, 1920, 320);
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        Label texto1 = new Label("SISTEMA BIBLIOTECARIO");
        texto1.setFont(new Font("Arial", Font.PLAIN, 50));
        texto1.setForeground(Color.WHITE);
        pTitulo.add(texto1);
        
        Panel pMedioContenedor = new Panel(new FlowLayout(FlowLayout.CENTER, 80, 80));
        
        Panel pMedio = new Panel();
        pMedio.setPreferredSize(new Dimension(800, 300));
        pMedio.setLayout(new GridLayout(2,2,40,40));
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,160));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        
        Button bLibro = new Button("REGISTRAR LIBRO");
        Button bUsuario = new Button("REGISTRAR USUARIO");
        Button bPrestamo = new Button("REGISTRAR PRESTAMO");
        Button bDevolucion = new Button("REGISTRAR DEVOLUCION");
        Button bConsultar = new Button("REGISTRAR LIBRO");
        
        Button bInformacion = new Button("CONSULTAR INFORMACION");
        bInformacion.setPreferredSize(new Dimension(300, 50));
        
        pMedio.add(bLibro);
        pMedio.add(bUsuario);
        pMedio.add(bPrestamo);
        pMedio.add(bDevolucion);
        
        pMedioContenedor.add(pMedio);
        
        pInferior.add(bInformacion);
        
        add(pTitulo, BorderLayout.NORTH);
        add(pMedioContenedor, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);
        
        bDevolucion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new VDevolucion();
            dispose();
            }
        });
        bPrestamo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new VPrestamo();
            dispose();
            }
        });
        bLibro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new VLibro();
            dispose();
            }
        });
        bUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new VUsuario();
            dispose();
            }
        });
        bInformacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new VConsultar();
            dispose();
            }
        });
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
        
        setVisible(true); 
    }
}
