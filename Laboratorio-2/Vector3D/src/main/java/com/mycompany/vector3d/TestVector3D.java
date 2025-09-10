package com.mycompany.vector3d;
public class TestVector3D {
    public static void main(String[] args) {
        // Vectores de prueba
        Vector3D v1 = new Vector3D(1, 2, 3);
        Vector3D v2 = new Vector3D(4, 5, 6);
        Vector3D v3 = new Vector3D(2, 4, 6); // Paralelo a vestor1

        System.out.println("=== VECTORES 3D ===");
        System.out.println("v1 = " + v1);
        System.out.println("v2 = " + v2);
        System.out.println("v3 = " + v3);

        System.out.println("\n=== OPERACIONES BÁSICAS ===");
        System.out.println("a) v1 + v2 = " + v1.suma(v2));
        System.out.println("b) v1 * 2 = " + v1.multiplica(2));
        System.out.println("c) |v1| = " + v1.longitud());
        System.out.println("d) v1 normalizado = " + v1.normalizar());
        System.out.println("e) v1 · v2 = " + v1.productoEscalar(v2));
        System.out.println("f) v1 × v2 = " + v1.productoVectorial(v2));

        System.out.println("\n=== COMPARACIONES ===");
        System.out.println("v1 == v2? " + v1.equals(v2));
        System.out.println("v1 == new Vector3D(1, 2, 3)? " + v1.equals(new Vector3D(1, 2, 3)));

        System.out.println("\n=== VECTOR CERO ===");
        Vector3D cero = new Vector3D();
        System.out.println("Vector cero: " + cero);
        System.out.println("Longitud del vector cero: " + cero.longitud());

        System.out.println("\n=== VECTOR UNITARIO ===");
        Vector3D unitario = new Vector3D(1, 0, 0);
        System.out.println("Vector unitario: " + unitario);
        System.out.println("Longitud del vector unitario: " + unitario.longitud());
    }
}
