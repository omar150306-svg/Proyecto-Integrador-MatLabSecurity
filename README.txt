MatLabSecurity es un sistema de gestión de control de acceso diseñado para 
administrar la entrada y salida de usuarios en un laboratorio. El proyecto 
implementa conceptos de Programación Orientada a Objetos (POO) en 
Java.

MatLabSecurity/
│
├──  src/
│   │
│   ├──  dominio/                    [Capa de Dominio - Lógica de Negocio]
│   │   ├── Persona.java               [Clase base abstracta]
│   │   ├── Usuario.java               [Subclase con sobrecarga de métodos]
│   │   ├── Acceso.java                [Registro de entrada/salida]
│   │   └── Reporte.java               [Gestión de reportes]
│   │
│   └──  presentacion/               [Capa de Presentación - Interfaz]
│       ├── MatLabSecurity.java        [Clase principal y autenticación]
│       ├── MenuPrincipal.java         [Menú principal del sistema]
│       ├── MenuUsuarios.java          [Gestión de usuarios]
│       ├── MenuAccesos.java           [Registro de accesos]
│       └── MenuReportes.java          [Reportes y análisis]
│
└──  README.txt                      [Este archivo]