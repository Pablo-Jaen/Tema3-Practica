package Models;

public class Propietario {
    private int codigo = 0;
    private static int propietariosCreados = 0;
    private String propietario;
    private String contrasenia;
    private String direccion;
    private String tlf;
    Vivienda vivienda1;
    Vivienda vivienda2;

    //Consgtructor
    public Propietario(String propietario, String contrasenia) {
        propietariosCreados++;
        codigo = propietariosCreados;
        this.propietario = propietario;
        this.contrasenia = contrasenia;
        direccion = "";
        tlf = "";
        vivienda1 = null;
        vivienda2 = null;
    }

    //Getters y setters


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public static int getPropietariosCreados() {
        return propietariosCreados;
    }

    public static void setPropietariosCreados(int propietariosCreados) {
        Propietario.propietariosCreados = propietariosCreados;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTlf() {
        return tlf;
    }

    public void setTlf(String tlf) {
        this.tlf = tlf;
    }

    public Vivienda getVivienda1() {
        return vivienda1;
    }

    public void setVivienda1(Vivienda vivienda1) {
        this.vivienda1 = vivienda1;
    }

    public Vivienda getVivienda2() {
        return vivienda2;
    }

    public void setVivienda2(Vivienda vivienda2) {
        this.vivienda2 = vivienda2;
    }

    //Otros metodos
    public static boolean crearPropietarios () {
        if (propietariosCreados >= 2) return false;
        return true;
    }

    public static boolean haypropietarios () {
        if (propietariosCreados == 0) return false;
        return true;
    }
}
