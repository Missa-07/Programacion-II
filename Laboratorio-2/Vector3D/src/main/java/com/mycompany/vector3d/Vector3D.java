package com.mycompany.vector3d;
public class Vector3D {
    private double x;
    private double y;
    private double z;
    
    public Vector3D() {
        this(0, 0, 0);
    }
    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    // a) Suma de vectores//
    public Vector3D suma(Vector3D otro) {
        return new Vector3D(x + otro.x, y + otro.y, z + otro.z);
    }
    // b) Multiplicación por escalar//
    public Vector3D multiplica(double escalar) {
        return new Vector3D(escalar * x, escalar * y, escalar * z);
    }
    // c) Longitud del vector//
    public double longitud() {
        return Math.sqrt(x*x + y*y + z*z);
    }
    // d) Vector normalizado//
    public Vector3D normalizar() {
        double len = longitud();
        if (len < 1e-10) throw new ArithmeticException("Vector cero");
        return new Vector3D(x/len, y/len, z/len);
    }
    // e) Producto escalar//
    public double productoEscalar(Vector3D otro) {
        return x * otro.x + y * otro.y + z * otro.z;
    }
    // f) Producto vectorial//
    public Vector3D productoVectorial(Vector3D otro) {
        return new Vector3D(
            y * otro.z - z * otro.y,
            z * otro.x - x * otro.z,
            x * otro.y - y * otro.x
        );
    }
    
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vector3D vector = (Vector3D) obj;
        return Math.abs(x - vector.x) < 1e-10 &&
               Math.abs(y - vector.y) < 1e-10 &&
               Math.abs(z - vector.z) < 1e-10;
    }
}
