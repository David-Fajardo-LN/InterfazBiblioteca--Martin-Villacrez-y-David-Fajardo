/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VConsultar extends Frame{
    public VConsultar(){
        
        setLayout(new BorderLayout());
        setSize(1900,1080);
        setBackground(Color.WHITE);
        
        Panel pTitulo = new Panel();
        pTitulo.setBackground(Color.BLACK);
        pTitulo.setLayout(new FlowLayout(FlowLayout.CENTER,0,30));
        
        Label tTitulo = new Label("CONSULTAR INFORMACION");
        tTitulo.setFont(new Font("Arial", Font.PLAIN,50));
        tTitulo.setForeground(Color.WHITE);
        
        pTitulo.add(tTitulo);
        
        
        Panel pMedioContenedor = new Panel();
        pMedioContenedor.setLayout(new BorderLayout());

        Panel colchonSuperior = new Panel();
        colchonSuperior.setPreferredSize(new Dimension(1900, 200));
        pMedioContenedor.add(colchonSuperior, BorderLayout.NORTH);


        Panel pMedio = new Panel();
        pMedio.setPreferredSize(new Dimension(1200, 400));
        pMedio.setLayout(new GridLayout(4, 2, 20, 20));

        
        Label isbn = new Label("ISBN: ");
        isbn.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFI = new TextField(20);
        tFI.setFont(new Font("Arial", Font.PLAIN, 24));

        
        Label tituloLibro = new Label("TITULO DEL LIBRO: ");
        tituloLibro.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFT = new TextField(20);
        tFT.setFont(new Font("Arial", Font.PLAIN, 24));

        
        Label cedula = new Label("CEDULA: ");
        cedula.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFC = new TextField(20);
        tFC.setFont(new Font("Arial", Font.PLAIN, 24));

        
        Label nombre = new Label("NOMBRE DEL USUARIO: ");
        nombre.setFont(new Font("Arial", Font.PLAIN, 30));
        TextField tFN = new TextField(20);
        tFN.setFont(new Font("Arial", Font.PLAIN, 24));

        
        pMedio.add(isbn);
        pMedio.add(tFI);

        pMedio.add(tituloLibro);
        pMedio.add(tFT);

        pMedio.add(cedula);
        pMedio.add(tFC);

        pMedio.add(nombre);
        pMedio.add(tFN);

        
        Panel pMedioCentrado = new Panel(new FlowLayout(FlowLayout.CENTER));
        pMedioCentrado.add(pMedio);
        pMedioContenedor.add(pMedioCentrado, BorderLayout.CENTER);
        
        
        Panel pInferior = new Panel();
        pInferior.setPreferredSize(new Dimension(1900,320));
        pInferior.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));
        
        Button bConsultar = new Button("CONSULTAR");
        bConsultar.setPreferredSize(new Dimension(300,100));
        
        Button bSalir = new Button("SALIR");
        bSalir.setPreferredSize(new Dimension(300,100));
        
        pInferior.add(bConsultar);
        pInferior.add(bSalir);
        
        
        add(pTitulo, BorderLayout.NORTH);
        add(pMedioContenedor, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);
        
        
        bConsultar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                Frame resultado = new Frame();
                resultado.setLayout(new BorderLayout());
                resultado.setSize(1900,1080);
                resultado.setBackground(Color.WHITE);

                
                Panel pTituloR = new Panel();
                pTituloR.setBackground(Color.BLACK);
                pTituloR.setLayout(new FlowLayout(FlowLayout.CENTER,0,30));

                Label tTituloR = new Label("INFORMACION CONSULTADA");
                tTituloR.setFont(new Font("Arial", Font.PLAIN,50));
                tTituloR.setForeground(Color.WHITE);

                pTituloR.add(tTituloR);

                
                Panel pCentroR = new Panel();
                pCentroR.setLayout(new GridBagLayout());
                pCentroR.setBackground(Color.WHITE);

                
                Panel cuadroGris = new Panel();
                cuadroGris.setPreferredSize(new Dimension(1000,500));
                cuadroGris.setBackground(Color.LIGHT_GRAY);
                cuadroGris.setLayout(new GridLayout(6,1,20,20));

                
                Label l1 = new Label("ISBN: " + tFI.getText());
                l1.setFont(new Font("Arial", Font.PLAIN,25));

                Label l2 = new Label("TITULO: " + tFT.getText());
                l2.setFont(new Font("Arial", Font.PLAIN,25));

                Label l3 = new Label("CEDULA: " + tFC.getText());
                l3.setFont(new Font("Arial", Font.PLAIN,25));

                Label l4 = new Label("NOMBRE: " + tFN.getText());
                l4.setFont(new Font("Arial", Font.PLAIN,25));

                Label l5 = new Label("CONSULTA REALIZADA CORRECTAMENTE");
                l5.setFont(new Font("Arial", Font.PLAIN,25));

                
                cuadroGris.add(l1);
                cuadroGris.add(l2);
                cuadroGris.add(l3);
                cuadroGris.add(l4);
                cuadroGris.add(l5);

                pCentroR.add(cuadroGris);

                
                Panel pInferiorR = new Panel();
                pInferiorR.setPreferredSize(new Dimension(1900,320));
                pInferiorR.setLayout(new FlowLayout(FlowLayout.CENTER,50,50));

                
                Button bOtra = new Button("CONSULTAR OTRO");
                bOtra.setPreferredSize(new Dimension(300,100));

                Button bVolver = new Button("SALIR");
                bVolver.setPreferredSize(new Dimension(300,100));

                pInferiorR.add(bOtra);
                pInferiorR.add(bVolver);

                
                resultado.add(pTituloR, BorderLayout.NORTH);
                resultado.add(pCentroR, BorderLayout.CENTER);
                resultado.add(pInferiorR, BorderLayout.SOUTH);

                
                bOtra.addActionListener(new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new VConsultar();
                        resultado.dispose();
                    }
                });

                
                bVolver.addActionListener(new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new VPrincipal();
                        resultado.dispose();
                    }
                });

                
                resultado.setVisible(true);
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
        new VConsultar();
    }
}