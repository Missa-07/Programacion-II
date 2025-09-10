package com.mycompany.algebravectorial;
public class AlgebraVectorial {
    private double x;
    private double y;
    private double z;

    public AlgebraVectorial() {
        this(0, 0, 0);
    }
    public AlgebraVectorial(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getZ() {
        return z;
    }
    public AlgebraVectorial suma(AlgebraVectorial otro) {
        return new AlgebraVectorial(x + otro.x, y + otro.y, z + otro.z);
    }
    public AlgebraVectorial resta(AlgebraVectorial otro) {
        return new AlgebraVectorial(x - otro.x, y - otro.y, z - otro.z);
    }
    public double productoEscalar(AlgebraVectorial otro) {
        return x * otro.x + y * otro.y + z * otro.z;
    }
    public double longitud() {
        return Math.sqrt(x * x + y * y + z * z);
    }
    // a) Perpendicular: |a + b| = |a - b| //
    public boolean perpendicularA(AlgebraVectorial otro) {
        double sumaLong = this.suma(otro).longitud();
        double restaLong = this.resta(otro).longitud();
        return Math.abs(sumaLong - restaLong) < 1e-10;
    }
    // b) Perpendicular: |a - b| = |b - a| //
    public boolean perpendicularB(AlgebraVectorial otro) {
        double resta1 = this.resta(otro).longitud();
        double resta2 = otro.resta(this).longitud();
        return Math.abs(resta1 - resta2) < 1e-10;
    }
    // c) Perpendicular: a · b = 0 //
    public boolean perpendicularC(AlgebraVectorial otro) {
        return Math.abs(this.productoEscalar(otro)) < 1e-10;
    }
    // d) Perpendicular: |a + b|² = |a|² + |b|² //
    public boolean perpendicularD(AlgebraVectorial otro) {
        double sumaCuad = Math.pow(this.suma(otro).longitud(), 2);
        double cuad1 = Math.pow(this.longitud(), 2);
        double cuad2 = Math.pow(otro.longitud(), 2);
        return Math.abs(sumaCuad - (cuad1 + cuad2)) < 1e-10;
    }
    // e) Paralela: a = r*b //
    public boolean paralelaE(AlgebraVectorial otro) {
        if (this.longitud() < 1e-10 || otro.longitud() < 1e-10)
            return true;
        double razonX = x / otro.x;
        double razonY = y / otro.y;
        double razonZ = z / otro.z;

        return Math.abs(razonX - razonY) < 1e-10 &&
                Math.abs(razonY - razonZ) < 1e-10;
    }
    // f) Paralela: a × b = 0 //
    public boolean paralelaF(AlgebraVectorial otro) {
        double comp1 = y * otro.z - z * otro.y;
        double comp2 = z * otro.x - x * otro.z;
        double comp3 = x * otro.y - y * otro.x;

        return Math.abs(comp1) < 1e-10 &&
                Math.abs(comp2) < 1e-10 &&
                Math.abs(comp3) < 1e-10;
    }
    // g) Proyección de a sobre b //
    public AlgebraVectorial proyeccion(AlgebraVectorial otro) {
        double producto = this.productoEscalar(otro);
        double longCuad = Math.pow(otro.longitud(), 2);
        if (longCuad < 1e-10)
            throw new ArithmeticException("Vector cero");
        double factor = producto / longCuad;
        return new AlgebraVectorial(
                factor * otro.x,
                factor * otro.y,
                factor * otro.z);
    }
    // h) Componente de a en b //
    public double componente(AlgebraVectorial otro) {
        double producto = this.productoEscalar(otro);
        double longitud = otro.longitud();
        if (longitud < 1e-10)
            throw new ArithmeticException("Vector cero");
        return producto / longitud;
    }
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}
