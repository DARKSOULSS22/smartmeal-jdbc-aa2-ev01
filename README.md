# Smart Meal — Módulo de Gestión de Usuarios (Java + JDBC)

**Aprendiz:** Pedro Pablo Rivas Arboleda  
**Ficha:** 3336129  
**Programa:** Análisis y Desarrollo de Software (ADSO) — SENA  
**Evidencia:** `GA7-220501096-AA2-EV01` — Codificación de módulos del software  

## Estructura del Proyecto (Maven)

```text
PEDROPABLORIVAS_AA2_EV01/
├── pom.xml                                                 # Dependencia mysql-connector-j 8.4.0
├── repositorio_git.txt                                     # Enlace al repositorio remoto en Git
├── README.md                                               # Documentacion del proyecto
├── .gitignore                                              # Archivos ignorados por Git
├── database/
│   └── smart_meal.sql                                      # Script SQL de la tabla USUARIO
└── src/main/java/com/smartmeal/
    ├── config/
    │   └── ConexionBD.java                                 # Gestion de conexion JDBC con MySQL
    ├── model/
    │   └── Usuario.java                                    # Entidad / Modelo de datos
    ├── dao/
    │   └── UsuarioDAO.java                                 # Operaciones CRUD (PreparedStatement)
    └── main/
        └── MainApp.java                                    # Clase principal de prueba CRUD
```

## Instrucciones de Ejecución

1. Ejecuta el script `database/smart_meal.sql` en MySQL Workbench o phpMyAdmin.
2. Verifica las credenciales (`USER` y `PASSWORD`) en `src/main/java/com/smartmeal/config/ConexionBD.java`.
3. Abre la carpeta `PEDROPABLORIVAS_AA2_EV01` en NetBeans, IntelliJ IDEA o VS Code como proyecto Maven y ejecuta `MainApp.java`.
