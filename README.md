# Sistema de Conversión de Kilómetros a Millas con Sockets TCP en Java

Este proyecto es una aplicación cliente-servidor desarrollada en **Java** utilizando **Sockets TCP** e **Interfaz Gráfica de Usuario (GUI) con Java Swing**. Corresponde al **Ejercicio 4**, el cual permite convertir una distancia expresada en kilómetros a su equivalente en millas procesando la solicitud de manera exclusiva en el servidor.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java (JDK 8 o superior)
- **Comunicación en Red:** Sockets TCP (`ServerSocket`, `Socket`)
- **Interfaz Gráfica:** Java Swing / AWT
- **Concurrencia:** Hilos (`Thread`, `SubProcesoCliente`)
- **Control de Versiones:** Git & GitHub

---

## 🏗️ Arquitectura del Proyecto

El proyecto está dividido en dos partes independientes:

```text
SocketKmAMillas/
├── cliente/                # Proyecto Cliente Java
│   └── src/
│       └── kilometros/
│           └── cliente/
│               ├── Principal.java
│               └── vistas/VentanaPrincipal.java
└── servidor/               # Proyecto Servidor Java
    └── src/
        └── kilometros/
            ├── Principal.java
            ├── modelo/CalculoKmAMillas.java
            ├── servidor/ServidorTcp.java y SubProcesoCliente.java
            └── vistas/VentanaPrincipal.java
```

1. **Servidor (`/servidor`)**:
   - Escucha conexiones en el puerto de red `9007` (configurable).
   - Administra conexiones concurrentes asignando a cada cliente un hilo (`SubProcesoCliente`).
   - Realiza el cálculo exclusivo de la conversión ($1\text{ km} = 0.621371\text{ millas}$).
   - Muestra un registro de actividades (*logs*) en tiempo real.

2. **Cliente (`/cliente`)**:
   - Interfaz gráfica Swing para conectar/desconectar del servidor especificando Dirección IP y Puerto.
   - Formulario para enviar el valor de **Kilómetros (km)**.
   - Valida los datos antes de enviarlos (formato numérico no vacío y mayor o igual a cero).
   - Recibe y muestra la respuesta devuelta por el servidor con el valor equivalente en **Millas** y una respuesta explicativa.

---

## 🚀 Cómo Iniciar el Proyecto (Uso de 2 Terminales)

Para probar la comunicación Cliente-Servidor, abre **dos terminales** desde la carpeta raíz del repositorio o proyecto:

### 📌 Terminal 1: Servidor

1. Navega a la carpeta `src` del servidor:
   ```bash
   cd SocketKmAMillas/servidor/src
   ```
   *(o si ya estás dentro de `SocketKmAMillas`: `cd servidor/src`)*

2. Compila y ejecuta la clase principal del servidor:
   ```bash
   javac kilometros/Principal.java
   java kilometros.Principal
   ```

3. En la interfaz gráfica que se abre, haz clic en el botón **"INICIAR"** (escuchará por defecto en el puerto `9007`).

---

### 📌 Terminal 2: Cliente

1. Navega a la carpeta `src` del cliente:
   ```bash
   cd SocketKmAMillas/cliente/src
   ```
   *(o si ya estás dentro de `SocketKmAMillas`: `cd cliente/src`)*

2. Compila y ejecuta la clase principal del cliente:
   ```bash
   javac kilometros/cliente/Principal.java
   java kilometros.cliente.Principal
   ```

3. En la interfaz gráfica del cliente:
   - Ingresa la dirección IP (`localhost` para pruebas locales) y el puerto (`9007`).
   - Haz clic en **"Conectar"**.
   - Pásate a la pestaña **"CONVERSIÓN DE KILÓMETROS"**, ingresa un valor (ej. `10`) y presiona el botón **"CONVERTIR"**.

---

## ⚙️ Ejecución desde IDE (NetBeans / Eclipse / VS Code / IntelliJ)

1. Abre los proyectos `servidor` y `cliente` por separado.
2. Ejecuta la clase principal del Servidor (`kilometros.Principal.java`).
3. Presiona **INICIAR** en la ventana del servidor.
4. Ejecuta la clase principal del Cliente (`kilometros.cliente.Principal.java`).
5. Conéctate y realiza la conversión.

---

## 📝 Autor / Estudiante

- **Materia:** Sistemas Distribuidos
- **Parcial:** Ejercicio 4 - Conversión de kilómetros a millas
