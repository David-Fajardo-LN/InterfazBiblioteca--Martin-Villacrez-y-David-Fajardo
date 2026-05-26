/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;
import Consultas.VConsultaLibro;
import Consultas.VConsultaUsuario;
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
        
        
        Panel pCentro = new Panel();
        pCentro.setLayout(new FlowLayout(FlowLayout.CENTER,100,300));
        
        
        Button bLibro = new Button("CONSULTAR LIBRO");
        bLibro.setPreferredSize(new Dimension(300,100));
        
        Button bUsuario = new Button("CONSULTAR USUARIO");
        bUsuario.setPreferredSize(new Dimension(300,100));
        
        
        pCentro.add(bLibro);
        pCentro.add(bUsuario);
        
        
        add(pTitulo, BorderLayout.NORTH);
        add(pCentro, BorderLayout.CENTER);
        
        
        bLibro.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new VConsultaLibro();
                dispose();
            }
        });
        
        
        bUsuario.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new VConsultaUsuario();
                dispose();
            }
        });
        
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new VConsultar();
    }
}