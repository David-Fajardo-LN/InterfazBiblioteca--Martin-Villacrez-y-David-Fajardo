/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IntefazClases;
import java.awt.*;
import java.awt.ActiveEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author User
 */
public class VPrestamo extends Frame{
    public VPrestamo(){
        setLayout(new BorderLayout());
        setSize(1900, 1080);
        setBackground(Color.WHITE);
        
        Panel pTitulo = new Panel();
        pTitulo.setBounds(0, 0, 1920, 320);
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        Label texTitulo = new Label("REGISTRAR PRESTAMO");
        texTitulo.setFont(new Font("Arial", Font.PLAIN,50));
        texTitulo.setForeground(Color.WHITE);
        
        pTitulo.add(texTitulo);
        
        Panel pMedioContenedor = new Panel();
        pMedioContenedor.setLayout(new BorderLayout());

        Panel colchonSuperior = new Panel();
        colchonSuperior.setPreferredSize(new Dimension(1900, 250));
        pMedioContenedor.add(colchonSuperior, BorderLayout.NORTH);


        Panel pMedio = new Panel();
        pMedio.setPreferredSize(new Dimension(1000, 120));
        pMedio.setLayout(new GridLayout(3, 2, 20, 20));

        Label ced = new Label("CEDULA DEL SOLICITANTE: ");
        ced.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFB = new TextField(20);
        tFB.setFont(new Font("Arial", Font.PLAIN, 24));

        Label ISBN = new Label("ISBN DEL LIBRO: ");
        ISBN.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFP = new TextField(20);
        tFP.setFont(new Font("Arial", Font.PLAIN, 24));
        
        Label codP = new Label("CODIGO DE PRESTAMO: ");
        codP.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFcP = new TextField(20);
        tFcP.setFont(new Font("Arial", Font.PLAIN, 24));

        pMedio.add(ced);
        pMedio.add(tFB);
        pMedio.add(ISBN);
        pMedio.add(tFP);
        pMedio.add(codP);
        pMedio.add(tFcP);

        Panel pMedioCentrado = new Panel(new FlowLayout(FlowLayout.CENTER));
        pMedioCentrado.add(pMedio);
        pMedioContenedor.add(pMedioCentrado, BorderLayout.CENTER);
        
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));
        
        Button bCancelar = new Button("CANCELAR");
        bCancelar.setPreferredSize(new Dimension(300, 100));
        Button bAceptar = new Button("ACEPTAR");
        bAceptar.setPreferredSize(new Dimension(300, 100));
        
        pInferior.add(bCancelar);
        pInferior.add(bAceptar);
        
        add(pMedioContenedor, BorderLayout.CENTER);
        add(pTitulo, BorderLayout.NORTH);
        add(pInferior, BorderLayout.SOUTH);
        setVisible(true);
        
        bAceptar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            new PGenerado();
            setVisible(false);
            }
        });
        
        bCancelar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                new VPrincipal();
                setVisible(false);
            }
        });
        
        
    }
    public static void main(String[] args) {
            new VPrestamo();
    }
}
