package com.example.activitatfinalcontenedor;

import java.util.HashMap;

public class Contenedor {
    private HashMap<String, String> materialesContenedores = new HashMap<>();
    private String contestacion;
    private String tipoContenedor;

    public Contenedor() {
        materialesContenedores.put("papel", "Azul");
        materialesContenedores.put("carton", "Azul");
        materialesContenedores.put("periodico", "Azul");
        materialesContenedores.put("revistas", "Azul");
        materialesContenedores.put("sobres", "Azul");

        materialesContenedores.put("plastico", "Amarillo");
        materialesContenedores.put("lata", "Amarillo");
        materialesContenedores.put("briks", "Amarillo");
        materialesContenedores.put("botellas de plastico", "Amarillo");
        materialesContenedores.put("envoltorios", "Amarillo");

        materialesContenedores.put("vidrio", "Verde");
        materialesContenedores.put("botellas de vidrio", "Verde");
        materialesContenedores.put("tarros de vidrio", "Verde");
        materialesContenedores.put("frascos", "Verde");

        materialesContenedores.put("organico", "Marron");
        materialesContenedores.put("restos de comida", "Marron");
        materialesContenedores.put("cascara de frutas", "Marron");
        materialesContenedores.put("hojas", "Marron");
        materialesContenedores.put("restos de cafe", "Marron");

        materialesContenedores.put("residuos", "Gris");
        materialesContenedores.put("pañales", "Gris");
        materialesContenedores.put("colillas", "Gris");
        materialesContenedores.put("polvo", "Gris");
        materialesContenedores.put("papel sucio", "Gris");
    }
    public void verificar(String entradaTexto) {
        String material = entradaTexto.toLowerCase().trim();
        if (materialesContenedores.containsKey(material)) {
            String contenedorCorrecto = materialesContenedores.get(material);
            setContestacion("Material Correcto, El material " + material + " debe ir al contenedor " + contenedorCorrecto + ".");
        } else {
            setContestacion("Material Incorrecto, El material " + material + " no pertenece a ningún contenedor válido.");
        }
    }

    public void comprobarMaterial(String entradaTexto,String contenedorSeleccionado) {
        String material = entradaTexto.toLowerCase().trim();
        String contenedorCorrecto = "";
        String textoError = "Error, El material " + material + " no está en ningún contenedor.";
        String textoCorrecto = "Correcto, El material " + material + " es correcto para el contenedor ";
        String textoIncorrecto = "Incorrecto, El material " + material + " pertenece al contenedor ";
        setTipoContenedor(contenedorSeleccionado);
        if (materialesContenedores.containsKey(material)) {
            contenedorCorrecto = materialesContenedores.get(material);
            if (contenedorCorrecto.equals(contenedorSeleccionado)) {
                setContestacion(textoCorrecto + contenedorSeleccionado + ".");
            } else {
                setContestacion(textoIncorrecto + contenedorCorrecto + ", no al " + contenedorSeleccionado + ".");
            }
        } else {
            setContestacion(textoError);
        }
    }
    public String getContestacion() {
        return contestacion;
    }

    public void setContestacion(String contestacion) {
        this.contestacion = contestacion;
    }

    public String getTipoContenedor() {
        return tipoContenedor;
    }

    public void setTipoContenedor(String tipoContenedor) {
        switch (tipoContenedor.toLowerCase()) {
            case "amarillo":
                this.tipoContenedor = "button-yellow";
                break;
            case "azul":
                this.tipoContenedor = "button-blue";
                break;
            case "gris":
                this.tipoContenedor = "button-grey";
                break;
            case "marron":
                this.tipoContenedor = "button-brown";
                break;
            case "verde":
                this.tipoContenedor = "button-green";
                break;
            default:
                this.tipoContenedor = "";
                break;
        }

    }

    public HashMap<String, String> getMaterialesContenedores() {
        return materialesContenedores;
    }

    public void setMaterialesContenedores(HashMap<String, String> materialesContenedores) {
        this.materialesContenedores = materialesContenedores;
    }
}
