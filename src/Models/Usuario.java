package Models;

public class Usuario {

    //Creacion de los atributos
    private int codigo = 0;
    private static int usuarioCreados = 0;
    private String usuario;
    private String contrasenia;
    private String Direccion;
    private String tlf;
    private boolean esAdmin;
    private Reserva reserva1;
    private Reserva reserva2;

    //Constructor
    public Usuario(String usuario, String contrasenia) {
        usuarioCreados++;
        this.codigo = usuarioCreados;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        esAdmin = false;
        Direccion = "";
        tlf = "";
        reserva1 = null;
        reserva2 = null;
    }

    //Getters y setters


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public static int getUsuarioCreados() {
        return usuarioCreados;
    }

    public static void setUsuarioCreados(int usuarioCreados) {
        Usuario.usuarioCreados = usuarioCreados;
    }

    public String getUsuario() {
        return this.usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    public String getTlf() {
        return tlf;
    }

    public void setTlf(String tlf) {
        this.tlf = tlf;
    }

    public boolean isEsAdmin() {
        return esAdmin;
    }

    public void setEsAdmin(boolean esAdmin) {
        this.esAdmin = esAdmin;
    }

    public Reserva getReserva1() {
        return reserva1;
    }

    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    //Otros metodos

    //Metodo para saber si se pueden crear usuarios o ya hemos llegado al maximo
    public static boolean crearUsuarios () {
        if (usuarioCreados >= 2) return false;
        return true;
    }

    public static boolean hayUsuarios () {
        if (usuarioCreados == 0) return false;
        return true;
    }
    public String verReservas () {
        String reservas = "";
        if (reserva1 == null) reservas = "No hay reservas realizadas";
        if (reserva1 != null) {
            reservas += "Reserva "+ reserva1.getCodigo() + ", usuario: "
                    + usuario + ", vivienda: " + reserva1.getVivienda();
            if (reserva2 != null) {
                reservas += "Reserva "+ reserva2.getCodigo() + ", usuario: "
                        + usuario + ", vivienda: " + reserva2.getVivienda();
            }
        }
        return reservas;
    }

    public String pintaUsuario () { //Se deberia mostrar contraseña?
        return """
                Nombre Usuario: %s
                Contraseña: %s
                Telefono: %s
                Direccion: %s
                """.formatted(usuario,contrasenia,tlf,Direccion);
    }




    //toString

    @Override
    public String toString() {
        return "Usuario{" +
                "codigo=" + codigo +
                ", usuario='" + usuario + '\'' +
                ", contrasenia='" + contrasenia + '\'' +
                ", Direccion='" + Direccion + '\'' +
                ", tlf='" + tlf + '\'' +
                ", esAdmin=" + esAdmin +
                ", reserva1=" + reserva1 +
                ", reserva2=" + reserva2 +
                '}';
    }
}
