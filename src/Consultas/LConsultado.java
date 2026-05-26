/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Consultas;
import Principal.VPrincipal;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LConsultado extends Frame{
    public LConsultado(){
        
        setLayout(new BorderLayout());
        setSize(1900,1080);
        setBackground(Color.WHITE);

        
        Panel pTitulo = new Panel();
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER,0,30));
        
        Label tTitulo = new Label("INFORMACION DEL LIBRO");
        tTitulo.setFont(new Font("Arial", Font.PLAIN,50));
        tTitulo.setForeground(Color.WHITE);
        
        pTitulo.add(tTitulo);

        
        Panel pCentro = new Panel();
        pCentro.setLayout(new GridBagLayout());
        pCentro.setBackground(Color.WHITE);

        
        Panel cuadroGris = new Panel();
        cuadroGris.setPreferredSize(new Dimension(1000,350));
        cuadroGris.setBackground(Color.LIGHT_GRAY);
        cuadroGris.setLayout(new GridLayout(3,1,20,20));

        
        Label l1 = new Label("ISBN: 0102030405");
        l1.setFont(new Font("Arial", Font.PLAIN,25));

        Label l2 = new Label("TITULO: CIEN ANOS DE SOLEDAD");
        l2.setFont(new Font("Arial", Font.PLAIN,25));

        Label l3 = new Label("CONSULTA REALIZADA CORRECTAMENTE");
        l3.setFont(new Font("Arial", Font.PLAIN,25));

        
        cuadroGris.add(l1);
        cuadroGris.add(l2);
        cuadroGris.add(l3);

        
        pCentro.add(cuadroGris);

        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));

        
        Button bConsultarOtro = new Button("CONSULTAR OTRO");
        bConsultarOtro.setPreferredSize(new Dimension(300,100));

        Button bSalir = new Button("SALIR");
        bSalir.setPreferredSize(new Dimension(300,100));

        
        pInferior.add(bConsultarOtro);
        pInferior.add(bSalir);

        
        add(pTitulo, BorderLayout.NORTH);
        add(pCentro, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);

        
        bConsultarOtro.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new VConsultaLibro();
                dispose();
            }
        });

        
        bSalir.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new VPrincipal();
                dispose();
            }
        });

        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new LConsultado();
    }
}