/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import static org.junit.jupiter.api.Assertions.*;
import implementaciones.RaicesFunciones;
import java.util.function.DoubleUnaryOperator;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Edith Ramirez
 */
public class RaicesFuncionesTest {
    
     private final RaicesFunciones rf = new RaicesFunciones();

    /**
     * Prueba del metodo de Biseccion con la funcion
     * f(x) = 4x^3 - 6x^2 + 7x - 2.3
     */
    @Test
    public void testBiseccion() {
        DoubleUnaryOperator f = (x) -> 4 * Math.pow(x, 3) - 6 * Math.pow(x, 2) + 7 * x - 2.3;

        double xi = 0.0;
        double xf = 1.0;
        double eamax = 0.0001;

        double raiz = rf.biseccion(f, xi, xf, eamax);

        System.out.println("Metodo Biseccion:");
        System.out.println("Raiz aproximada: " + raiz);
        System.out.println("f(raiz): " + f.applyAsDouble(raiz));
        System.out.println("Iteraciones: " + rf.getIteraciones());

        assertEquals(0, f.applyAsDouble(raiz), 0.0001, "La raiz encontrada no es suficientemente precisa");
    }

    /**
     * Prueba del metodo de Regla Falsa con la funcion
     * g(x) = x^2 * sqrt(|cos(x)|) - 5
     */
    @Test
    public void testReglaFalsa() {
        DoubleUnaryOperator g = (x) -> Math.pow(x, 2) * Math.sqrt(Math.abs(Math.cos(x))) - 5;

        double xi = 2.0;
        double xf = 3.0;
        double eamax = 0.0001;

        double raiz = rf.reglaFalsa(g, xi, xf, eamax);

        System.out.println("Metodo Regla Falsa:");
        System.out.println("Raiz aproximada: " + raiz);
        System.out.println("g(raiz): " + g.applyAsDouble(raiz));
        System.out.println("Iteraciones: " + rf.getIteraciones());

        assertEquals(0, g.applyAsDouble(raiz), 0.0001, "La raiz encontrada no es suficientemente precisa");
    }

    /**
     * Prueba del metodo de Newton-Raphson con la funcion
     * h(x) = x^3 - x - 2
     */
    @Test
    public void testNewtonRaphson() {
        DoubleUnaryOperator h = (x) -> Math.pow(x, 3) - x - 2;
        DoubleUnaryOperator dh = (x) -> 3 * Math.pow(x, 2) - 1;

        double xi = 1.5;
        double eamax = 0.0001;

        double raiz = rf.newtonRaphson(h, dh, xi, eamax);

        System.out.println("Metodo Newton-Raphson:");
        System.out.println("Raiz aproximada: " + raiz);
        System.out.println("h(raiz): " + h.applyAsDouble(raiz));
        System.out.println("Iteraciones: " + rf.getIteraciones());

        assertEquals(0, h.applyAsDouble(raiz), 0.0001, "La raiz encontrada no es suficientemente precisa");
    }

    /**
     * Prueba del metodo de la Secante con la funcion
     * k(x) = x^3 - x - 2
     */
    @Test
    public void testSecante() {
        DoubleUnaryOperator k = (x) -> Math.pow(x, 3) - x - 2;

        double x1 = 1.0;
        double x2 = 2.0;
        double eamax = 0.0001;

        double raiz = rf.secante(k, x1, x2, eamax);

        System.out.println("Metodo Secante:");
        System.out.println("Raiz aproximada: " + raiz);
        System.out.println("k(raiz): " + k.applyAsDouble(raiz));
        System.out.println("Iteraciones: " + rf.getIteraciones());

        assertEquals(0, k.applyAsDouble(raiz), 0.0001, "La raiz encontrada no es suficientemente precisa");
    }
}