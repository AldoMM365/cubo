package com.aldo;

import java.util.Arrays;

public class Cubo {

    private final int width;
    private final int height;

    public Cubo(int width, int height) {
        this.width = width;
        this.height = height;
    }
    private final double projectionAngle = Math.PI / 6;
    private final double[][] transformMatrix = new double[][]{
        {1, 0, 0, 0},
        {0, 1, 0, 0},
        {0, 0, 1, 0},
        {0, 0, 0, 1}
    };
    private final double[][] vertices = new double[][]{
        {0, 0, 0},
        {100, 0, 0},
        {0, 100, 0},
        {-100, 0, 0},
        {0, -100, 0},
        {0, 0, 100},
        {100, 0, 0},
        {0, 100, 0},
        {-100, 0, 0},
        {0, -100, 0},
        {100, 0, 0},
        {0, 0, -100},
        {0, 100, 0},
        {0, 0, 100},
        {-100, 0, 0},
        {0, 0, -100}
    };

    public int[][] getLinesFor2d() {
        int[][] lines = new int[vertices.length][2];
        double[][] ansMatrix = new double[4][];
        for (int i = 0; i < 4; i++){
            ansMatrix[i] = transformMatrix[i].clone();
        }
        for (int i = 0; i < vertices.length; i++) {
            double[][] vertexMatrix = new double[][]{
                {1, 0, 0, vertices[i][0]},
                {0, 1, 0, vertices[i][1]},
                {0, 0, 1, vertices[i][2]},
                {0, 0, 0, 1}
            };
            multiplyMatrix(ansMatrix, vertexMatrix);
            lines[i][0] = (int) primeX(ansMatrix[0][3], ansMatrix[2][3]);
            lines[i][1] = (int) primeY(ansMatrix[1][3], ansMatrix[2][3]);
        }
        return lines;
    }
    public void move(double x, double y, double z){
        double[][] traslationMatrix = new double[][]{
            {1, 0, 0, x},
            {0, 1, 0, y},
            {0, 0, 1, z},
            {0, 0, 0, 1}
        };
        multiplyMatrix(transformMatrix, traslationMatrix);   
    }

    public void rotateX(int degrees) {
        double cos = Math.cos(degToRad(degrees));
        double sin = Math.sin(degToRad(degrees));
        double[][] rotationMatrix = new double[][]{
            {1, 0, 0, 0},
            {0, cos, -sin, 0},
            {0, sin, cos, 0},
            {0, 0, 0, 1}
        };
        multiplyMatrix(transformMatrix, rotationMatrix);
    }

    public void rotateY(int degrees) {
        double cos = Math.cos(degToRad(degrees));
        double sin = Math.sin(degToRad(degrees));
        double[][] rotationMatrix = new double[][]{
            {cos, 0, sin, 0},
            {0, 1, 0, 0},
            {-sin, 0, cos, 0},
            {0, 0, 0, 1}
        };
        multiplyMatrix(transformMatrix, rotationMatrix);
    }

    public void rotateZ(int degrees) {
        double cos = Math.cos(degToRad(degrees));
        double sin = Math.sin(degToRad(degrees));
        double[][] rotationMatrix = new double[][]{
            {cos, -sin, 0, 0},
            {sin, cos, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 1}
        };
        multiplyMatrix(transformMatrix, rotationMatrix);
    }

    public void zoom(double scale) {
        double[][] scaleMatrix = new double[][]{
            {scale, 0, 0, 0},
            {0, scale, 0, 0},
            {0, 0, scale, 0},
            {0, 0, 0, 1}
        };
        multiplyMatrix(transformMatrix, scaleMatrix);
    }

    private void multiplyMatrix(double[][] a, double[][] b) {
        for (double[] row : a) {
            double[] newRow = new double[a.length];
            for (int j = 0; j < b[0].length; j++) {
                newRow[j] = 0;
                for (int k = 0; k < b.length; k++) {
                    newRow[j] += row[k] * b[k][j];
                }
            }
            System.arraycopy(newRow, 0, row, 0, row.length);
        }
    }

    private double primeX(double x, double z) {
        //return width / 2 + x / z;
        return width / 2 + x + Math.cos(projectionAngle) * z;
    }

    private double primeY(double y, double z) {
        //return width / 2 + y / z;
        return height / 2 + y + Math.sin(projectionAngle) * z;
    }
    
    private double degToRad(int deg){
        return deg * Math.PI / 180;
    }
}
