/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IntefazClases;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author User
 */
public class VDevolucion extends Frame{
    public VDevolucion(){
        
        setLayout(new BorderLayout());
        setSize(1900, 1080);
        setBackground(Color.WHITE);
        
        Panel pTitulo = new Panel();
        pTitulo.setBounds(0, 0, 1920, 320);
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        Label texTitulo = new Label("REGISTRAR DEVOLUCION");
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
        pMedio.setLayout(new GridLayout(2, 2, 20, 20));

        Label codBib = new Label("CODIGO DEL BIBLIOTECARIO: ");
        codBib.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFB = new TextField(20);
        tFB.setFont(new Font("Arial", Font.PLAIN, 24));

        Label codPrest = new Label("CODIGO DEL PRESTAMO: ");
        codPrest.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFP = new TextField(20);
        tFP.setFont(new Font("Arial", Font.PLAIN, 24));

        pMedio.add(codBib);
        pMedio.add(tFB);
        pMedio.add(codPrest);
        pMedio.add(tFP);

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
            new DGenerada();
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
        new VDevolucion();
    }
}
