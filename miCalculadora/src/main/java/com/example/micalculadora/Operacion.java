package com.example.micalculadora;

public class Operacion {
    private double operadorA;
    private double operadorB;
    private String tipoOperacion;
    private double resultado;

    public Operacion() {
        limpiar();
    }

    public void setOperadorA(double operadorA) {
        this.operadorA = operadorA;
    }

    public void setOperadorB(double operadorB) {
        this.operadorB = operadorB;
    }

    public double getOperadorA() {
        return operadorA;
    }

    public double getOperadorB() {
        return operadorB;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public void limpiar() {
        operadorA = 0;
        operadorB = 0;
        tipoOperacion = "";
        resultado = 0;
    }

    public double calcular() {
        switch (tipoOperacion) {
            case "+":
                resultado = operadorA + operadorB;
                break;
            case "-":
                resultado = operadorA - operadorB;
                break;
            case "*":
                resultado = operadorA * operadorB;
                break;
            case "/":
                if (operadorB != 0) {
                    resultado = operadorA / operadorB;
                } else {
                    resultado = 0;
                }
                break;
            default:
                System.out.println("Operación no reconocida");
                resultado = 0;
        }
        return resultado;
    }
}
