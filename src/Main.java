import Models.Propietario;
import Models.Usuario;

void main() {

    Usuario usuarioRef = null;
    Usuario user1 = null;
    Usuario user2 = null;

    Propietario prop1 = null;
    Propietario prop2 = null;
    Propietario propRef = null;

    String usuario = "", contrasenia = "";
    int op, op2;
    boolean ejecutar = true, logueado = false;


        IO.println("Bievenido/a al sistema de Gestion de viviendo jpBNB: ");

        do {
            op = Integer.parseInt(IO.readln("""
                SISTEMA DE INICIO DE SESION
                1. Iniciar Sesion
                2. Registrarse
                3. Salir
                Elige una opcion:\s
                """));

            switch (op) {
                case 1 : {

                    if (!Usuario.hayUsuarios() && !Propietario.haypropietarios()){
                        IO.println("No hay usuarios ni propietarios en la aplicacion");
                    } else {
                        if (!Usuario.hayUsuarios()) IO.println("AVISO: No hay usuarios en la aplicacion");
                        if (!Propietario.haypropietarios()) IO.println("AVISO: No hay propietarios en la aplicacion");
                        do {
                            usuario = IO.readln("Introduce usuario: ");
                            contrasenia = IO.readln("Introduce contraseña: ");

                            if (user1 != null && user1.getUsuario().equalsIgnoreCase(usuario) && user1.getContrasenia().equals(contrasenia)) {
                                usuarioRef = user1;
                                logueado = true;
                            } else if (user2 != null && user2.getUsuario().equalsIgnoreCase(usuario) && user2.getContrasenia().equals(contrasenia)) {
                                usuarioRef = user2;
                                logueado = true;
                            } else if (prop1 != null && prop1.getPropietario().equalsIgnoreCase(usuario) && prop1.getContrasenia().equals(contrasenia)) {
                                propRef = prop1;
                                logueado = true;
                            } else if (prop2 != null && prop2.getPropietario().equalsIgnoreCase(usuario) && prop2.getContrasenia().equals(contrasenia)) {
                                propRef = prop2;
                                logueado = true;
                            } else {
                                IO.println("Credenciales incorrectas");
                            }

                        } while (!logueado);

                    }


                    break;
                }
                case 2 : {

                    //Hacemos este if para saber si se ha llegado al maximo de usuarios creados (2)
                    if (!Usuario.crearUsuarios() && !Propietario.crearPropietarios()){
                        IO.println("Lo sentimos, ya has llegado al limite de usuario y propietarios que se pueden crear");
                    } else {

                        do {

                            op2 = Integer.parseInt(IO.readln("""
                        1. Registrarse como usuario
                        2. Registrarse como propietario
                        Elige una opcion:\s
                        """));

                            if (op2 != 1 && op2 != 2) IO.println("Opcion incorrecta");

                        } while (op2 != 1 && op2 != 2);

                        switch (op2) {
                            case 1: {
                                if (!Usuario.crearUsuarios()) IO.println("No se pueden crear mas usuarios");
                                else {

                                    IO.println("REGISTRO DE USUARIO");

                                    usuario = IO.readln("Introduce usuario: ");
                                    contrasenia = IO.readln("Introduce contraseña: ");

                                    if (user1 == null) {
                                        user1 = new Usuario(usuario, contrasenia);
                                        usuarioRef = user1;
                                        logueado = true;

                                    } else if (user2 == null) {
                                        user2 = new Usuario(usuario, contrasenia);
                                        usuarioRef = user2;
                                        logueado = true;
                                    }
                                }

                                break;
                            }

                            case 2: {
                                if (!Propietario.crearPropietarios()) IO.println("No se pueden crear mas usuarios");
                                else {

                                    IO.println("REGISTRO DE PROPIETARIOS");

                                    usuario = IO.readln("Introduce usuario: ");
                                    contrasenia = IO.readln("Introduce contraseña: ");

                                    if (prop1 == null) {
                                        prop1 = new Propietario(usuario, contrasenia);
                                        propRef = prop1;
                                        logueado = true;

                                    } else if (prop2 == null) {
                                        prop2 = new Propietario(usuario, contrasenia);
                                        propRef = prop2;
                                        logueado = true;
                                    }
                                }

                                break;
                            }
                            default: IO.println("Opcion invalida");
                        }


                    }

                    break;
                }
                case 3 : {
                    ejecutar = false;
                    break;
                }
                default: IO.println("Opcion incorrecta");
            }



        } while (ejecutar && !logueado);

        //Entramos en la aplicacion una vez iniciado sesion

        if (usuarioRef != null) {
            IO.println("Bienvenida %s, busque un alojamiento para sus próximas vacaciones".formatted(usuarioRef.getUsuario()));
        } else if (propRef != null) {
            IO.println("Bienvenida %s, gestione sus viviendas en alquiler".formatted(propRef.getPropietario()));
        }

        //Aqui segun el tipo de usuario que sea le aparecera un menu

}
