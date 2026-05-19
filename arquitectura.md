# Arquitectura de MyWallet

## 1. Patrón arquitectónico aplicado

El proyecto aplica una **arquitectura en capas de dos niveles** (Layered Architecture),
inspirada en el patrón **MVC simplificado** (Model-View-Controller sin controlador
explícito), estructurada así:

```
┌──────────────────────────────────────────────────┐
│  CAPA DE PRESENTACIÓN  (paquete: view)           │
│   LoginFrame  ──►  VentanaPrincipal              │
│   (JFrame)         (JFrame)                      │
└─────────────────────┬────────────────────────────┘
                      │  usa getters/setters
                      ▼
┌──────────────────────────────────────────────────┐
│  CAPA DE LÓGICA / MODELO  (paquete: core)        │
│                                                  │
│   <<abstract>>                                   │
│   Movimiento                                     │
│   - descripcion: String                          │
│   - monto: double                                │
│   - fecha: String                                │
│   + getTipo(): String  (abstracto)               │
│   + getDetalleEspecifico(): String (abstracto)   │
│        ▲               ▲                         │
│        │               │    (herencia)           │
│   Ingreso           Egreso                       │
│   - fuente: String  - prioridad: int             │
│                                                  │
│   GestorFinanzas                                 │
│   - movimientos: ArrayList<Movimiento>           │
│   + agregarMovimiento(Movimiento)                │
│   + getMovimientos(): ArrayList<Movimiento>      │
└──────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────┐
│  PUNTO DE ENTRADA  (paquete: main)               │
│   Main.main()  →  new LoginFrame().setVisible()  │
└──────────────────────────────────────────────────┘
```

---

## 2. Pilares de POO aplicados

### Abstracción
`Movimiento` es una **clase abstracta** que define el contrato común de todos los
movimientos financieros. Los métodos `getTipo()` y `getDetalleEspecifico()` son
abstractos: obligan a cada subclase a definir su propia implementación, sin
exponer cómo lo hace.

### Encapsulamiento
Todos los atributos del modelo son `private`. La capa de presentación accede
a ellos **únicamente** a través de métodos públicos (`getDescripcion()`,
`getMonto()`, etc.), nunca directamente.

```
// CORRECTO — la vista accede solo via getter
m.getDescripcion()

// INCORRECTO — acceso directo (no existe porque es private)
m.descripcion
```

### Herencia
`Ingreso` y `Egreso` heredan de `Movimiento` con `extends`. Cada una añade
su atributo específico y proporciona la implementación concreta de los métodos
abstractos.

```
Movimiento  (abstract)
   ├── Ingreso   → agrega: fuente (String)
   └── Egreso    → agrega: prioridad (int)
```

---

## 3. Patrones de diseño presentes

| Patrón | Dónde se aplica |
|--------|-----------------|
| **Template Method** | `Movimiento` define la estructura; `Ingreso`/`Egreso` rellenan los detalles abstractos |
| **Observer** | Los `ActionListener` / `ChangeListener` de Swing (botón Guardar, cmbTipo, sliderPrioridad) |
| **Factory implícito** | `guardarMovimiento()` decide qué objeto crear (`Ingreso` o `Egreso`) según el `JComboBox` |
| **Singleton de datos** | `GestorFinanzas` es la única fuente de verdad; se crea una instancia en el login y se pasa a la ventana principal |

---

## 4. Flujo de datos de la aplicación

```
Usuario llena el formulario (view)
        │
        ▼
btnGuardar → guardarMovimiento()
        │   Lee JTextField, JComboBox, JSlider
        │   Valida campos y monto
        │
        ├─ tipo == "Ingreso"  →  new Ingreso(desc, monto, fecha, fuente)
        └─ tipo == "Egreso"   →  new Egreso(desc, monto, fecha, prioridad)
                │
                ▼
        gestor.agregarMovimiento(movimiento)
                │  ArrayList<Movimiento> en memoria
                ▼
        actualizarTabla()
                │  recorre gestor.getMovimientos()
                ▼
        modeloTabla.addRow(...)  →  JTable refresca automáticamente
```

---

## 5. Estructura de archivos

```
MyWallet/
└── src/
    ├── core/
    │   ├── Movimiento.java        ← clase abstracta (modelo base)
    │   ├── Ingreso.java           ← subclase con fuente
    │   ├── Egreso.java            ← subclase con prioridad
    │   └── GestorFinanzas.java    ← repositorio en memoria
    ├── view/
    │   ├── LoginFrame.java        ← ventana de autenticación
    │   └── VentanaPrincipal.java  ← ventana principal (tabs, menú, tabla)
    └── main/
        └── Main.java              ← punto de entrada (main)
```

---

## 6. Cómo convertir el código a vista JFrame en NetBeans (Matisse)

El código actual es **Swing puro** escrito a mano. Para abrirlo en el **diseñador
visual Matisse** de NetBeans y poder arrastrar componentes, hay que seguir estos
pasos:

### Paso 1 — Crear un nuevo JFrame Form en NetBeans

1. Clic derecho sobre el paquete `view` → **New → JFrame Form...**
2. Nombrar la clase igual: `LoginFrame` (o crear con otro nombre temporal).
3. NetBeans creará dos archivos:
   - `LoginFrame.java` — el código Java
   - `LoginFrame.form` — el XML del diseñador visual

### Paso 2 — Diseñar la interfaz arrastrando componentes

En la pestaña **Design**, arrastrar desde la paleta:

| Componente | Matisse palette |
|-----------|-----------------|
| `JTextField` | Swing Controls → Text Field |
| `JPasswordField` | Swing Controls → Password Field |
| `JButton` | Swing Controls → Button |
| `JLabel` | Swing Controls → Label |
| `JComboBox` | Swing Controls → Combo Box |
| `JSlider` | Swing Controls → Slider |
| `JTable` | Swing Controls → Table |
| `JTabbedPane` | Swing Containers → Tabbed Pane |
| `JMenuBar` | Swing Menus → Menu Bar |

### Paso 3 — Migrar la lógica al archivo generado

Matisse genera automáticamente el bloque `initComponents()` (dentro de
`//GEN-BEGIN:initComponents` ... `//GEN-END:initComponents`). **Ese bloque
no se toca.** La lógica propia (validaciones, eventos, guardarMovimiento, etc.)
se escribe **fuera** de ese bloque, igual que está hoy en el código.

```java
// Generado por Matisse — NO editar manualmente
// <editor-fold defaultstate="collapsed" desc="Generated Code">
private void initComponents() { ... }
// </editor-fold>

// Tu código va aquí — fuera del bloque generado
private void validarLogin() { ... }
private void guardarMovimiento() { ... }
```

### Paso 4 — Asignar nombres a los componentes

En la vista Design, clic derecho sobre cada componente → **Properties** →
campo **Variable Name**. Usar los mismos nombres del código actual:
`txtUsuario`, `txtContrasena`, `cmbTipo`, `sliderPrioridad`, etc.

### Paso 5 — Enlazar eventos desde el diseñador

Clic derecho sobre un botón → **Events → Action → actionPerformed**.
NetBeans abre el método generado y allí se llama a tu lógica:

```java
private void btnGuardarActionPerformed(ActionEvent evt) {
    guardarMovimiento();
}
```

---

> **Nota:** El código actual compila y ejecuta perfectamente sin archivos `.form`.
> Matisse solo es necesario si quieres editar visualmente la interfaz.
> Para compilar y correr: **Run → Run Project** (o F6) en NetBeans.
