package com.aldo;

import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JFrame;

public class GUI extends JFrame {
    final Cubo cubo = new Cubo(1000, 1000);
    private JButton
            buttonRotateLeft,
            buttonRotateRight,
            buttonRotateUp,
            buttonRotateDown,
            buttonRotateFront,
            buttonRotateBack,
            buttonZoomIn,
            buttonZoomOut,
            buttonMoveLeft,
            buttonMoveRight,
            buttonMoveUp,
            buttonMoveDown,
            buttonMoveFront,
            buttonMoveBack;
    public GUI(){
        super();
        init();
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        int[][] coordenadas = cubo.getLinesFor2d();
        int lastX = coordenadas[0][0];
        int lastY = coordenadas[0][1];
        for (int i = 1; i < coordenadas.length; i++) {
            g.drawLine(lastX, lastY, coordenadas[i][0], coordenadas[i][1]);
            lastX = coordenadas[i][0];
            lastY = coordenadas[i][1];
        }
    }
    
    private void init() {
        setSize(1000, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        setLayout(null);
        
        buttonRotateLeft = new JButton("Girar");
        buttonRotateLeft.setLocation(50, 500);
        buttonRotateLeft.setSize(100, 50);
        buttonRotateLeft.addActionListener((e) -> {
            cubo.rotateY(-10);
            repaint();
        });
        add(buttonRotateLeft);
        
        buttonRotateRight = new JButton("Girar");
        buttonRotateRight.setLocation(850, 500);
        buttonRotateRight.setSize(100, 50);
        buttonRotateRight.addActionListener((e) -> {
            cubo.rotateY(10);
            repaint();
        });
        add(buttonRotateRight);
        
        buttonRotateUp = new JButton("Girar");
        buttonRotateUp.setLocation(450, 50);
        buttonRotateUp.setSize(100, 50);
        buttonRotateUp.addActionListener((e) -> {
            cubo.rotateX(10);
            repaint();
        });
        add(buttonRotateUp);
        
        buttonRotateDown = new JButton("Girar");
        buttonRotateDown.setLocation(450, 900);
        buttonRotateDown.setSize(100, 50);
        buttonRotateDown.addActionListener((e) -> {
            cubo.rotateX(-10);
            repaint();
        });
        add(buttonRotateDown);
        
        buttonRotateFront = new JButton("Rotar Z");
        buttonRotateFront.setLocation(850, 900);
        buttonRotateFront.setSize(100, 50);
        buttonRotateFront.addActionListener((e) -> {
            cubo.rotateZ(-10);
            repaint();
        });
        add(buttonRotateFront);
        
        buttonRotateBack = new JButton("Rotar Z");
        buttonRotateBack.setLocation(50, 900);
        buttonRotateBack.setSize(100, 50);
        buttonRotateBack.addActionListener((e) -> {
            cubo.rotateZ(10);
            repaint();
        });
        add(buttonRotateBack);
        
        buttonZoomIn = new JButton("Zoom +");
        buttonZoomIn.setLocation(50, 50);
        buttonZoomIn.setSize(100, 50);
        buttonZoomIn.addActionListener((e) -> {
            cubo.zoom(1.1);
            repaint();
        });
        add(buttonZoomIn);
        
        buttonZoomOut = new JButton("Zoom -");
        buttonZoomOut.setLocation(850, 50);
        buttonZoomOut.setSize(100, 50);
        buttonZoomOut.addActionListener((e) -> {
            cubo.zoom(0.9);
            repaint();
        });
        add(buttonZoomOut);
        
        buttonMoveLeft = new JButton("Mover");
        buttonMoveLeft.setLocation(160, 500);
        buttonMoveLeft.setSize(100, 50);
        buttonMoveLeft.addActionListener((e) -> {
            cubo.move(-10, 0, 0);
            repaint();
        });
        add(buttonMoveLeft);
        
        buttonMoveRight = new JButton("Mover");
        buttonMoveRight.setLocation(700, 500);
        buttonMoveRight.setSize(100, 50);
        buttonMoveRight.addActionListener((e) -> {
            cubo.move(10, 0, 0);
            repaint();
        });
        add(buttonMoveRight);
        
        buttonMoveUp = new JButton("Mover");
        buttonMoveUp.setLocation(450, 110);
        buttonMoveUp.setSize(100, 50);
        buttonMoveUp.addActionListener((e) -> {
            cubo.move(0, -10, 0);
            repaint();
        });
        add(buttonMoveUp);
        
        buttonMoveDown = new JButton("Mover");
        buttonMoveDown.setLocation(450, 840);
        buttonMoveDown.setSize(100, 50);
        buttonMoveDown.addActionListener((e) -> {
            cubo.move(0, 10, 0);
            repaint();
        });
        add(buttonMoveDown);
        
        buttonMoveFront = new JButton("Acercar");
        buttonMoveFront.setLocation(850, 840);
        buttonMoveFront.setSize(100, 50);
        buttonMoveFront.addActionListener((e) -> {
            cubo.move(0, 0, 10);
            repaint();
        });
        add(buttonMoveFront);
        
        buttonMoveBack = new JButton("Alejar");
        buttonMoveBack.setLocation(50, 840);
        buttonMoveBack.setSize(100, 50);
        buttonMoveBack.addActionListener((e) -> {
            cubo.move(0, 0, -10);
            repaint();
        });
        add(buttonMoveBack);
        
    }
}