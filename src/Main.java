import Models.Propietario;
import Models.Usuario;
import Utils.Utils;

void main() throws InterruptedException {

    Usuario usuarioRef = null;
    Usuario user1 = null;
    Usuario user2 = null;

    Propietario prop1 = null;
    Propietario prop2 = null;
    Propietario propRef = null;

    String usuario = "", contrasenia = "", usuarioMod, contraseniaMod, direccionMod, tlfMod;
    int op, op2, opcionUser = 0, opcionProp = 0, opcionModPerfil = 0;
    boolean ejecutar = true, logueado = false;

    //Opcion modperfil lo usamos para modificar el usuario (los que tenga mod igual)
    //Añadimos este while para cuando el usuario cierre sesion no se termine el programa
    while (ejecutar) {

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

        IO.println(Utils.limpiaPantalla());

        //MENU DE USUARIO
        if (usuarioRef != null) {
            IO.println("Bienvenido/a %s, busque un alojamiento para sus próximas vacaciones"
                    .formatted(usuarioRef.getUsuario()));
            //Utilizamos el utils para escribir el menu
            IO.println(Utils.menuUsuario());

            do {
                opcionUser = Integer.parseInt(IO.readln("Elige opcion (1-6): "));
                switch (opcionUser) {
                    case 1://Buscar alojamientos

                        break;
                    case 2://Ver reservas
                        Thread.sleep(1000);
                        IO.println(usuarioRef.verReservas());
                        break;
                    case 3://Modificar reservas perfil

                        break;
                    case 4://Ver perfil
                        IO.println(usuarioRef.pintaUsuario());
                        break;
                    case 5://Modificar perfil
                        IO.println("****TU PERFIL****");
                        IO.println(usuarioRef.pintaUsuario());
                        do {
                            opcionModPerfil = Integer.parseInt(IO.readln("""
                                1. Modificar usuario
                                2. Modificar contraseña
                                3. Modificar telefono
                                4. Modificar direccion
                                5. Salir
                                """));

                            switch (opcionModPerfil){
                                case 1:

                                    break;
                                case 2:

                                    break;
                                case 3:

                                    break;
                                case 4:

                                    break;
                                case 5:
                                    IO.println("Saliendo del sistema");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModPerfil != 5);

                        break;
                    case 6://Cerrar sesion
                        IO.println("Cerrando sesion");
                        Thread.sleep(1500);
                        break;
                    default: IO.println("Opcion invalida");
                }
            } while (opcionUser != 6);
        } else if (propRef != null) { //MENU DE PROPIETARIO
            IO.println("Bienvenido/a %s, gestione sus viviendas en alquiler".formatted(propRef.getPropietario()));
            IO.println(Utils.menuPropietario());

        }
    }

        //Aqui segun el tipo de usuario que sea le aparecera un menu

}
