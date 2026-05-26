/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Consultas;
import Principal.VConsultar;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VConsultaLibro extends Frame{
    public VConsultaLibro(){
        
        setLayout(new BorderLayout());
        setSize(1900,1080);
        setBackground(Color.WHITE);
        
        
        Panel pTitulo = new Panel();
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER,0,30));
        
        Label tTitulo = new Label("CONSULTAR LIBRO");
        tTitulo.setFont(new Font("Arial", Font.PLAIN,50));
        tTitulo.setForeground(Color.WHITE);
        
        pTitulo.add(tTitulo);
        
        
        Panel pMedioContenedor = new Panel();
        pMedioContenedor.setLayout(new BorderLayout());

        Panel colchonSuperior = new Panel();
        colchonSuperior.setPreferredSize(new Dimension(1900,250));
        pMedioContenedor.add(colchonSuperior, BorderLayout.NORTH);


        Panel pMedio = new Panel();
        pMedio.setPreferredSize(new Dimension(1000,120));
        pMedio.setLayout(new GridLayout(2,2,20,20));

        
        Label isbn = new Label("ISBN: ");
        isbn.setFont(new Font("Arial", Font.PLAIN,30));
        TextField tFI = new TextField(20);
        tFI.setFont(new Font("Arial", Font.PLAIN,24));

        
        Label tituloLibro = new Label("TITULO DEL LIBRO: ");
        tituloLibro.setFont(new Font("Arial", Font.PLAIN,30));
        TextField tFT = new TextField(20);
        tFT.setFont(new Font("Arial", Font.PLAIN,24));

        
        pMedio.add(isbn);
        pMedio.add(tFI);

        pMedio.add(tituloLibro);
        pMedio.add(tFT);

        
        Panel pMedioCentrado = new Panel(new FlowLayout(FlowLayout.CENTER));
        pMedioCentrado.add(pMedio);
        pMedioContenedor.add(pMedioCentrado, BorderLayout.CENTER);
        
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));
        
        
        Button bConsultar = new Button("CONSULTAR");
        bConsultar.setPreferredSize(new Dimension(300,100));
        
        Button bCancelar = new Button("CANCELAR");
        bCancelar.setPreferredSize(new Dimension(300,100));
        
        
        pInferior.add(bCancelar);
        pInferior.add(bConsultar);
        
        
        add(pTitulo, BorderLayout.NORTH);
        add(pMedioContenedor, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);
        
        
        bConsultar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new LConsultado();
                dispose();
            }
        });
        
        
        bCancelar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new VConsultar();
                dispose();
            }
        });
        
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new VConsultaLibro();
    }
}