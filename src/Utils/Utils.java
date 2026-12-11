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
            ╭──────────────────────────────────────────╮
            │     🔑 jpBNB · MENÚ DE PROPIETARIO       │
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
    public static String limpiaPantalla () {
        String espacios = "";
        for (int i = 0; i < 50; i++) {
            espacios += "\n";
        }
        return espacios;
    }

}
