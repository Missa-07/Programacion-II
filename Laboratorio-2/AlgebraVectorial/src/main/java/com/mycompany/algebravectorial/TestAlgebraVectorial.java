package com.mycompany.algebravectorial;
public class TestAlgebraVectorial {
    public static void main(String[] args) {
        // Sus vectores de prueba //
        AlgebraVectorial v1 = new AlgebraVectorial(1, 0, 0);
        AlgebraVectorial v2 = new AlgebraVectorial(0, 1, 0);
        AlgebraVectorial v3 = new AlgebraVectorial(2, 0, 0);
        AlgebraVectorial v4 = new AlgebraVectorial(1, 1, 1);
        
        System.out.println("=== VECTORES DE PRUEBA ===");
        System.out.println("v1 = " + v1);
        System.out.println("v2 = " + v2);
        System.out.println("v3 = " + v3);
        System.out.println("v4 = " + v4);
        
        System.out.println("\n=== PERPENDICULARIDAD ===");
        System.out.println("v1 ⊥ v2 (Método A): " + v1.perpendicularA(v2));
        System.out.println("v1 ⊥ v2 (Método B): " + v1.perpendicularB(v2));
        System.out.println("v1 ⊥ v2 (Método C): " + v1.perpendicularC(v2));
        System.out.println("v1 ⊥ v2 (Método D): " + v1.perpendicularD(v2));
        System.out.println("v1 ⊥ v3 (Método C): " + v1.perpendicularC(v3));
        
        System.out.println("\n=== PARALELISMO ===");
        System.out.println("v1 ∥ v3 (Método E): " + v1.paralelaE(v3));
        System.out.println("v1 ∥ v3 (Método F): " + v1.paralelaF(v3));
        System.out.println("v1 ∥ v2 (Método F): " + v1.paralelaF(v2));
        
        System.out.println("\n=== PROYECCIONES Y COMPONENTES ===");
        AlgebraVectorial proyeccion = v4.proyeccion(v1);
        System.out.println("Proyección de v4 sobre v1: " + proyeccion);
        
        double componente = v4.componente(v1);
        System.out.println("Componente de v4 en v1: " + componente);
        
        System.out.println("\n=== OPERACIONES BÁSICAS ===");
        System.out.println("v1 + v2 = " + v1.suma(v2));
        System.out.println("v1 - v2 = " + v1.resta(v2));
        System.out.println("v1 · v2 = " + v1.productoEscalar(v2));
        System.out.println("|v4| = " + v4.longitud());
    }
}
