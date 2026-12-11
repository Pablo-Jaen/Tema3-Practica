package Utils;

public class Utils {
    public static String menuUsuario() {
        return """
                 ╭──────────────────────────────────────────╮
                 │       🏠 jpBNB · MENÚ DE USUARIO         │
                 ├──────────────────────────────────────────┤
                 │  [1] 🔍 Búsqueda de alojamientos         │
                 │  [2] 📅 Ver mis reservas                 │
                 │  [3] ✏️  Modificar mis reservas          │
                 │  [4] 👤 Ver mi perfil                    │
                 │  [5] ⚙️  Modificar mi perfil             │
                 ├──────────────────────────────────────────┤
                 │  [6] 🚪 Cerrar sesión                    │
                 ╰──────────────────────────────────────────╯
                """;
    }

    public static String menuPropietario() {
        return """
                    Menú principal
                    1.- Ver mis viviendas en alquiler
                    2.- Editar mis viviendas
                    3.- Ver las reservas de mis viviendas
                    4.- Establecer un periodo de no disponible para una vivienda
                    5.- Ver mi perfil
                    6.- Modificar mi perfil
                    7.- Cerrar sesión
                """;
    }

    public static String menuAdmin() {
        return """
                ╭──────────────────────────────────────────────────╮
                │           🛠️  jpBNB · PANEL DE ADMIN             │
                ├──────────────────────────────────────────────────┤
                │  [1] 🏘️  Ver mis viviendas en alquiler           │
                │  [2] 📝 Editar mis viviendas                     │
                │  [3] 📋 Ver las reservas de mis viviendas        │
                │  [4] 🚫 Establecer periodo de no disponibilidad  │
                │  [5] 👤 Ver mi perfil                            │
                │  [6] ⚙️  Modificar mi perfil                      │
                ├──────────────────────────────────────────────────┤
                │  [7] 🚪 Cerrar sesión                            │
                ╰──────────────────────────────────────────────────╯
                """;
    }

    public static String logo() {
        return """
                Bievenido/a al sistema de Gestion de vivienda:
                   _       ____  _   _ ____  
                  (_)     |  _ \\| \\ | |  _ \\ 
                   _ _ __ | |_) |  \\| | |_) |
                  | | '_ \\|  _ <| . ` |  _ < 
                  | | |_) | |_) | |\\  | |_) |
                  | | .__/|____/|_| \\_|____/ 
                 _/ | |   🏠 Tu hogar lejos de casa
                |__/|_|   
                """;
    }

    public static String editarUsuario() {
        return """
                ╭──────────────────────────────────╮
                │       ⚙️  MODIFICAR PERFIL       │
                ├──────────────────────────────────┤
                │  [1] 👤 Editar usuario           │
                │  [2] 🔒 Editar contraseña        │
                │  [3] 📧 Editar email             │
                │  [4] 📱 Editar teléfono          │
                │  [5] 📍 Editar dirección         │
                ├──────────────────────────────────┤
                │  [6] 🚪 Salir                    │
                ╰──────────────────────────────────╯
                """;
    }
    public static String editarVivienda() {
        return """
                ╭──────────────────────────────────╮
                │      ⚙️ MODIFICAR VIVIENDA       │
                ├──────────────────────────────────┤
                │  [1] 👤 Editar nombre            │
                │  [2] 🔒 Editar localidad         │
                │  [3] 📧 Editar precio por noche  │
                │  [4] 📱 Editar numero huespedes  │
                │  [5] 📍 Editar dirección         │
                ├──────────────────────────────────┤
                │  [6] 🚪 Salir                    │
                ╰──────────────────────────────────╯
                """;
    }

    public static String limpiaPantalla() {
        String espacios = "";
        for (int i = 0; i < 50; i++) {
            espacios += "\n";
        }
        return espacios;
    }

}
