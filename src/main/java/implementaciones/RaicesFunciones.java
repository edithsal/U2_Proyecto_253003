/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import java.util.function.DoubleUnaryOperator;

/**
 *
 * @author Edith Ramirez
 */
public class RaicesFunciones {
    
// Atributo que guarda el numero de iteraciones realizadas
    private int iteraciones;

    /**
     * Regresa el numero de iteraciones realizadas en el ultimo calculo
     * @return numero de iteraciones
     */
    public int getIteraciones() {
        return iteraciones;
    }

    /**
     * Metodo de Biseccion
     * @param f funcion a evaluar
     * @param xi valor inicial del intervalo
     * @param xf valor final del intervalo
     * @param eamax error aproximado maximo permitido
     * @return raiz aproximada
     */
    public double biseccion(DoubleUnaryOperator f, double xi, double xf, double eamax) {
        iteraciones = 0;
        double xr = 0, xrold, ea;

        if (f.applyAsDouble(xi) * f.applyAsDouble(xf) > 0) {
            throw new IllegalArgumentException("No hay cambio de signo en el intervalo");
        }

        do {
            xrold = xr;
            xr = (xi + xf) / 2.0;
            iteraciones++;

            if (f.applyAsDouble(xi) * f.applyAsDouble(xr) < 0) {
                xf = xr;
            } else {
                xi = xr;
            }

            ea = Math.abs((xr - xrold) / xr);
        } while (ea > eamax);

        return xr;
    }

    /**
     * Metodo de Regla Falsa
     * @param f funcion a evaluar
     * @param xi valor inicial del intervalo
     * @param xf valor final del intervalo
     * @param eamax error aproximado maximo permitido
     * @return raiz aproximada
     */
    public double reglaFalsa(DoubleUnaryOperator f, double xi, double xf, double eamax) {
        iteraciones = 0;
        double xr = xi, xrold, ea;

        if (f.applyAsDouble(xi) * f.applyAsDouble(xf) > 0) {
            throw new IllegalArgumentException("No hay cambio de signo en el intervalo");
        }

        do {
            xrold = xr;
            xr = xf - (f.applyAsDouble(xf) * (xi - xf)) / (f.applyAsDouble(xi) - f.applyAsDouble(xf));
            iteraciones++;

            if (f.applyAsDouble(xi) * f.applyAsDouble(xr) < 0) {
                xf = xr;
            } else {
                xi = xr;
            }

            ea = Math.abs((xr - xrold) / xr);
        } while (ea > eamax);

        return xr;
    }

    /**
     * Metodo de Newton-Raphson
     * @param f funcion a evaluar
     * @param df derivada de la funcion
     * @param xi valor inicial
     * @param eamax error aproximado maximo permitido
     * @return raiz aproximada
     */
    public double newtonRaphson(DoubleUnaryOperator f, DoubleUnaryOperator df, double xi, double eamax) {
        iteraciones = 0;
        double xr = xi, xrold, ea;

        do {
            xrold = xr;
            double fxi = f.applyAsDouble(xrold);
            double dfxi = df.applyAsDouble(xrold);

            if (dfxi == 0) {
                throw new ArithmeticException("La derivada se anulo, no se puede continuar con Newton-Raphson");
            }

            xr = xrold - (fxi / dfxi);
            iteraciones++;

            ea = Math.abs((xr - xrold) / xr);
        } while (ea > eamax);

        return xr;
    }

    /**
     * Metodo de la Secante
     * @param f funcion a evaluar
     * @param x1 primer valor inicial
     * @param x2 segundo valor inicial
     * @param eamax error aproximado maximo permitido
     * @return raiz aproximada
     */
    public double secante(DoubleUnaryOperator f, double x1, double x2, double eamax) {
        iteraciones = 0;
        double xr = x2, xrold, ea;

        do {
            xrold = xr;
            double fx1 = f.applyAsDouble(x1);
            double fx2 = f.applyAsDouble(x2);

            if (fx2 - fx1 == 0) {
                throw new ArithmeticException("Division por cero en el metodo de la secante");
            }

            xr = x2 - fx2 * (x1 - x2) / (fx1 - fx2);
            iteraciones++;

            ea = Math.abs((xr - xrold) / xr);

            x1 = x2;
            x2 = xr;
        } while (ea > eamax);

        return xr;
    }
}