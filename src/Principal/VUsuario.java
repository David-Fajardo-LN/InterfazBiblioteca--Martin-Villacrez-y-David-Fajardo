/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import Secundarias.UGenerado;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VUsuario extends Frame{
    public VUsuario(){
        
        setLayout(new BorderLayout());
        setSize(1900, 1080);
        setBackground(Color.WHITE);
        
        Panel pTitulo = new Panel();
        pTitulo.setBounds(0, 0, 1920, 320);
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        Label texTitulo = new Label("Registrar usuario");
        texTitulo.setFont(new Font("Arial", Font.PLAIN,50));
        texTitulo.setForeground(Color.WHITE);
        
        pTitulo.add(texTitulo);
        
        Panel pMedioContenedor = new Panel();
        pMedioContenedor.setLayout(new BorderLayout());

        Panel colchonSuperior = new Panel();
        colchonSuperior.setPreferredSize(new Dimension(1900, 250));
        pMedioContenedor.add(colchonSuperior, BorderLayout.NORTH);


        Panel pMedio = new Panel();
        pMedio.setPreferredSize(new Dimension(1000, 300));
        pMedio.setLayout(new GridLayout(5, 2, 20, 20));

        Label cedula = new Label("Cedula: ");
        cedula.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFC = new TextField(20);
        tFC.setFont(new Font("Arial", Font.PLAIN, 24));

        Label nombre = new Label("Nombre: ");
        nombre.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFN = new TextField(20);
        tFN.setFont(new Font("Arial", Font.PLAIN, 24));

        Label direccion = new Label("Dirección: ");
        direccion.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFD = new TextField(20);
        tFD.setFont(new Font("Arial", Font.PLAIN, 24));

        Label nTelefonico = new Label("Número telefónico: ");
        nTelefonico.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFT = new TextField(20);
        tFT.setFont(new Font("Arial", Font.PLAIN, 24));
        
        Label cElectronico = new Label("Correo electrónico: ");
        cElectronico.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFE = new TextField(20);
        tFE.setFont(new Font("Arial", Font.PLAIN, 24));

        pMedio.add(cedula);
        pMedio.add(tFC);
        pMedio.add(nombre);
        pMedio.add(tFN);
        pMedio.add(direccion);
        pMedio.add(tFD);
        pMedio.add(nTelefonico);
        pMedio.add(tFT);
        pMedio.add(cElectronico);
        pMedio.add(tFE);

        Panel pMedioCentrado = new Panel(new FlowLayout(FlowLayout.CENTER));
        pMedioCentrado.add(pMedio);
        pMedioContenedor.add(pMedioCentrado, BorderLayout.CENTER);
        
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));
        
        Button bCancelar = new Button("Cancelar");
        bCancelar.setPreferredSize(new Dimension(300, 100));
        Button bAceptar = new Button("Aceptar");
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
            new UGenerado();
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
        new VUsuario();
    }
}