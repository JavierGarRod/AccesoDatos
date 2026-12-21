# 📁 UD1 · Lectura y escritura de ficheros en Java

Resumen práctico de los apuntes de **Acceso a Datos (UD1 – Ficheros)**.
Incluye los métodos de **lectura y escritura** de ficheros **TXT, CSV, JSON y XML**, con el código comentado.

## Índice

1. [Conceptos previos: `File` y flujos](#1-conceptos-previos-file-y-flujos)
2. [Ficheros TXT](#2-ficheros-txt)
3. [Ficheros CSV](#3-ficheros-csv)
4. [Ficheros JSON (librería Gson)](#4-ficheros-json-librería-gson)
5. [Ficheros XML](#5-ficheros-xml)
   - [DOM: lectura](#51-dom-lectura)
   - [DOM: escritura](#52-dom-escritura)
   - [SAX: lectura](#53-sax-lectura)
6. [Tabla resumen](#6-tabla-resumen)

---

## 1. Conceptos previos: `File` y flujos

### Clase `File`

- `File` representa una **ruta** (de fichero o directorio), **no su contenido**.
- Crear un `File` sobre una ruta que no existe **no lanza excepción**: los errores aparecen al usarlo. Por eso conviene comprobar antes con `exists()`.
- El constructor **no crea ficheros**, solo crea una referencia.

```java
// Referencia a un directorio (NO lo crea)
File directorio = new File("C:\\soraya");

// Referencia a un fichero dentro del directorio (tampoco lo crea todavía)
File fichero = new File(directorio, "fichero.txt");

try {
    // createNewFile() SÍ crea el fichero físico. Devuelve false si ya existía.
    boolean creado = fichero.createNewFile();
} catch (IOException e) {
    logger.error("Error al crear fichero: " + e.getMessage());
}

fichero.delete();                // Borra el fichero. Devuelve true si lo consiguió
directorio.exists();             // ¿Existe la ruta?
directorio.isDirectory();        // ¿Es un directorio?
directorio.isFile();             // ¿Es un fichero?

// Listar el contenido de un directorio (tiene que ser un directorio)
if (directorio.exists() && directorio.isDirectory()) {
    for (File f : directorio.listFiles()) {   // listFiles() → File[]; list() → String[]
        System.out.println(f.getName());
    }
}
```

> 💡 Cada sistema operativo usa un separador distinto (`\` en Windows, `/` en Linux/macOS). `File.separator` te da el correcto.

### Flujos (Streams)

Para manejar el **contenido** de un fichero hacen falta flujos:

| Tipo | Clases | Se usa con |
|------|--------|-----------|
| **Caracteres** (16 bits) | `Reader`, `Writer`, `FileReader`, `FileWriter` | Ficheros de texto: **txt, csv, json, xml** |
| **Bytes** (8 bits) | `InputStream`, `OutputStream` | Ficheros binarios: jpg, mp4… |

---

## 2. Ficheros TXT

### 2.1 Lectura: `FileReader` + `Scanner`

- `FileReader` → abre ("reserva") el fichero físico. Puede lanzar `FileNotFoundException` (excepción comprobada).
- `Scanner` → flujo que va leyendo del `FileReader` (palabra a palabra, línea a línea…).
- **Siempre** hay que cerrar el flujo (`finally` o *try-with-resources*). Al cerrar el `Scanner` también se cierra el `FileReader` que envuelve.

Fichero de ejemplo `fichero1.txt`:

```
Pepe 1.0 3.5 7.7
Marcos 2
Candela 10.0 11.1
```

Modelo:

```java
public class Persona {
    private String nombre;
    private List<Double> notas = new ArrayList<>();   // Cada persona tiene varias notas

    public Persona(String nombre) { this.nombre = nombre; }

    public String getNombre()       { return nombre; }
    public List<Double> getNotas()  { return notas; }
}
```

Lectura:

```java
public List<Persona> leePersonasFicheroTxt(String rutaYNombre) throws FileNotFoundException {
    List<Persona> personas = new ArrayList<>();
    Scanner in = null;
    try {
        // 1. Abrimos el fichero físico
        FileReader fichero = new FileReader(rutaYNombre);
        // 2. Creamos el flujo de lectura sobre el fichero
        in = new Scanner(fichero);

        // 3. Leemos línea a línea mientras queden líneas
        while (in.hasNextLine()) {
            // Creamos un Scanner auxiliar para trocear la línea en palabras
            Scanner linea = new Scanner(in.nextLine());
            // IMPORTANTE: forzamos el punto como separador decimal (ver nota abajo)
            linea.useLocale(Locale.ENGLISH);

            Persona p = new Persona(linea.next());   // Primera palabra: el nombre
            while (linea.hasNextDouble()) {          // El resto: notas (nº variable)
                p.getNotas().add(linea.nextDouble()); // "2" se guarda como 2.0
            }
            personas.add(p);
        }
    } finally {
        // 4. Cerramos SIEMPRE el flujo, aunque haya habido una excepción
        if (in != null) {
            in.close();   // Cierra también el FileReader
        }
    }
    return personas;
}
```

> ⚠️ **¿Por qué `useLocale(Locale.ENGLISH)`?** `Scanner` interpreta los números según la configuración regional del sistema. En un equipo en español el separador decimal es la coma, así que `1.0` no se reconoce como número: `hasNextDouble()` devuelve `false` y `nextDouble()` lanza `InputMismatchException`. Con `Locale.ENGLISH` (o `US`/`ROOT`) se usa siempre el punto.

Versión equivalente con **try-with-resources** (cierra solo el flujo):

```java
try (Scanner in = new Scanner(new FileReader(ruta))) {
    while (in.hasNextLine()) {
        System.out.println(in.nextLine());   // Imprime el fichero línea a línea
    }
}   // in.close() se llama automáticamente aquí
```

Métodos de lectura de `Scanner`: `hasNext()/next()` (palabra), `hasNextLine()/nextLine()` (línea), `hasNextDouble()/nextDouble()`, `hasNextInt()/nextInt()`.

### 2.2 Escritura: `FileWriter` + `PrintWriter`

1. `FileWriter` → crea/abre el fichero (`IOException`).
2. `PrintWriter` → flujo de salida con `print`, `println` y `printf`.

```java
public void escribePersonas(List<Persona> personas, String rutaFichero) {
    PrintWriter out = null;
    try {
        // 1. Abrimos el fichero en UTF-8 (Java 11+). Por defecto SOBRESCRIBE.
        FileWriter ficheroSalida = new FileWriter(rutaFichero, StandardCharsets.UTF_8);
        // 2. Flujo de salida con métodos cómodos (println, printf...)
        out = new PrintWriter(ficheroSalida);

        // 3. Escribimos persona a persona
        for (Persona p : personas) {
            // %-10s → texto alineado a la izquierda, 10 caracteres de ancho
            out.printf(Locale.ENGLISH, "%-10s", p.getNombre());
            for (double nota : p.getNotas()) {
                // %6.2f → número con 2 decimales, 6 caracteres de ancho
                out.printf(Locale.ENGLISH, "%6.2f", nota);
            }
            out.println();   // Salto de línea al terminar cada persona
        }
    } catch (IOException e) {
        logger.debug("IOException al escribir: " + e.getMessage());
    } finally {
        // 4. close() hace flush() y libera el fichero. Sin él, puede quedar vacío.
        if (out != null) {
            out.close();
        }
    }
}
```

**Modos de apertura del `FileWriter`:**

```java
new FileWriter(ruta);                                  // Sobrescribe (empieza vacío)
new FileWriter(ruta, true);                            // APPEND: añade al final
new FileWriter(ruta, StandardCharsets.UTF_8, true);    // Codificación + append (Java 11+)
```

- Si el fichero no existe, se crea. Si el **directorio** no existe → `FileNotFoundException` (subclase de `IOException`).

**Buffer y `flush()`:**

- La escritura no es inmediata: los datos van a un *buffer* y se vuelcan al llenarse o al cerrar.
- `flush()` fuerza el volcado sin cerrar; `close()` hace `flush()` y libera el fichero.
- `new PrintWriter(ficheroSalida, true)` activa el **autoflush** (volcado tras cada `println`/`printf`/`format`). Útil si otro proceso lee mientras se escribe (p. ej. un log), pero penaliza el rendimiento.

**Formatos de `printf`:** `%[flags][anchura][.decimales]tipo`

| Código | Significado | Código | Significado |
|--------|-------------|--------|-------------|
| `%d` | entero | `%c` | carácter |
| `%s` | String | `%f` | decimal, coma fija |
| `%e` | notación exponencial | `%g` | exponencial o coma fija |
| `%n` | salto de línea del SO | `%%` | el carácter `%` |

Flags: `-` alinea a la izquierda · `0` rellena con ceros · `+` muestra el signo.

> ⚠️ `printf` también depende del locale: en un sistema en español `%8.2f` escribe `7,70`. Si otro programa va a leer el fichero, fija el locale: `out.printf(Locale.ENGLISH, "%8.2f%n", nota);`. Si el formato no coincide con el parámetro se lanza `IllegalFormatException`.

---

## 3. Ficheros CSV

En un CSV **cada línea es un registro** y los **campos van separados por comas**. Se trata como un fichero de texto: se lee línea a línea y se trocea cada línea con `split`.

Fichero `personas.csv`:

```
Pepe, 1.0, 3.5, 7.7
Marcos, 2
Candela, 10.0, 8.1
```

### 3.1 Lectura

```java
public List<Persona> leePersonasFicheroCsv(String ruta) throws FileNotFoundException {
    List<Persona> personas = new ArrayList<>();
    Scanner in = null;
    try {
        in = new Scanner(new FileReader(ruta));

        while (in.hasNextLine()) {
            String linea = in.nextLine();            // "Pepe, 1.0, 3.5, 7.7"
            String[] campos = linea.split(",");      // ["Pepe", " 1.0", " 3.5", " 7.7"]

            // Los campos conservan el espacio tras la coma → trim() antes de convertir
            Persona p = new Persona(campos[0].trim());

            // Las líneas no tienen el mismo nº de notas → recorremos hasta campos.length
            for (int i = 1; i < campos.length; i++) {
                // Double.parseDouble SIEMPRE usa el punto decimal (no depende del locale)
                p.getNotas().add(Double.parseDouble(campos[i].trim()));
            }
            personas.add(p);
        }
    } finally {
        if (in != null) {
            in.close();
        }
    }
    return personas;
}
```

### 3.2 Escritura

Se escribe igual que un TXT, pero separando los campos con comas:

```java
public void escribePersonasCsv(List<Persona> personas, String ruta) {
    // try-with-resources: PrintWriter (y el FileWriter que envuelve) se cierran solos
    try (PrintWriter out = new PrintWriter(new FileWriter(ruta, StandardCharsets.UTF_8))) {
        for (Persona p : personas) {
            out.print(p.getNombre());                          // Primer campo: nombre
            for (double nota : p.getNotas()) {
                // Locale.ENGLISH para que el decimal sea punto y no coma
                out.printf(Locale.ENGLISH, ", %.1f", nota);    // Cada nota precedida de ", "
            }
            out.println();                                     // Un registro por línea
        }
    } catch (IOException e) {
        logger.error("Error al escribir el CSV: " + e.getMessage());
    }
}
```

---

## 4. Ficheros JSON (librería Gson)

**JSON** (*JavaScript Object Notation*) es un formato de texto para intercambio de datos, independiente del lenguaje. Extensión `.json`. En Java se usan librerías como **Gson** (Google) o **Jackson**.

### 4.1 Sintaxis básica

- Objeto → `{ }`. Propiedad y valor separados por `:`, y propiedades separadas por `,`.
- Nombres y textos entre comillas `" "`. Números, booleanos y `null` **sin comillas**.
- Colección de objetos → array `[ ]`, con los objetos separados por comas.

```json
{
  "id": "cust20230002",
  "nombre": "Karl",
  "edad": 30,
  "vip": true,
  "profesion": null,
  "hobbies": ["futbol", "lectura"],
  "cuentasBancarias": [
    { "iban": "ES21 1465 0100 72 2030876293", "entidad": "ingDirect" }
  ],
  "direcciones": [
    { "calle": "Feria", "numero": 21, "CP": 41007 }
  ]
}
```

### 4.2 Dependencia Maven

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

(O descargar el `.jar` y añadirlo al *Java Build Path* del proyecto.)

### 4.3 Lectura: de JSON a objetos (`fromJson`)

Modelo (los atributos deben llamarse **igual** que las propiedades del JSON):

```java
public class Empleado {
    private String identificador;
    private String nombreApellido;
    private int edad;
    private String empresa;
    // getters, setters y toString()
}
```

**Un solo objeto** (`Empleado.json`):

```java
public Empleado fromJsonToEmpleado(String ruta) {
    Gson gson = new Gson();                         // Objeto principal de Gson
    // try-with-resources para cerrar el FileReader
    try (FileReader fichero = new FileReader(ruta)) {
        // fromJson(origen, ClaseDestino) convierte el JSON en un objeto Empleado
        return gson.fromJson(fichero, Empleado.class);
    } catch (IOException e) {
        System.out.println("Error al leer empleado: " + e.getMessage());
        return null;
    }
}
```

**Array de objetos** (`empleados.json`, que empieza por `[ ]`): se lee como **array** de la clase.

```java
public List<Empleado> leeEmpleados(String rutaFichero) {
    try (FileReader fichero = new FileReader(rutaFichero)) {
        Gson gson = new Gson();
        // OJO: Empleado[].class (array), no Empleado.class
        Empleado[] empleadosArray = gson.fromJson(fichero, Empleado[].class);
        // Convertimos el array en una List
        return Arrays.asList(empleadosArray);
    } catch (Exception e) {
        System.out.println("Error al leer empleados: " + e.getMessage());
        return new ArrayList<>();
    }
}
```

### 4.4 Escritura: de objetos a JSON (`toJson`)

```java
public void escribeEmpleado(Empleado empleado, String ruta) {
    Gson gson = new Gson();
    // toJson convierte el objeto en un String con formato JSON
    String json = gson.toJson(empleado);

    // try-with-resources: se cierra el fichero aunque falle la escritura
    try (FileWriter fichero = new FileWriter(ruta)) {
        fichero.write(json);                        // Volcamos el String al fichero
    } catch (IOException e) {
        System.out.println("Error al escribir empleado: " + e.getMessage());
    }
}
```

`toJson` también acepta una lista o array de objetos y genera el `[ ... ]` correspondiente.

### 4.5 JSON "bonito" con `GsonBuilder`

Por defecto Gson escribe el JSON en **una sola línea**. `GsonBuilder` permite activar opciones antes de crear el objeto `Gson` (patrón *builder*: se encadenan opciones y `create()` devuelve el objeto configurado).

```java
Gson gson = new GsonBuilder()
        .setPrettyPrinting()    // Indenta el JSON para que sea legible
        .create();              // Devuelve el Gson ya configurado
```

---

## 5. Ficheros XML

**XML** es un metalenguaje: permite crear tus propias etiquetas. Los ficheros XML son texto con la información organizada **jerárquicamente**.

### Reglas de sintaxis (documento *bien formado*)

- Un **único elemento raíz** que contiene a todos los demás.
- Todas las etiquetas tienen apertura y cierre (o son vacías: `<jubilado/>`).
- Distingue **mayúsculas y minúsculas** y el anidamiento debe ser correcto.
- Los **atributos** van entre comillas.
- Los nombres no pueden contener espacios ni empezar por `xml`.
- Un documento **válido** además respeta un esquema (**DTD** o **XSD**). Todo documento válido está bien formado, pero no al revés.

```xml
<?xml version="1.0" encoding="UTF-8"?>        <!-- Declaración: debe ir en la 1ª línea -->
<empleados>                                   <!-- Elemento raíz -->
  <!-- Los comentarios los ignora el parser -->
  <empleado identificador="E001">             <!-- identificador es un ATRIBUTO -->
    <nombreApellido>Juan Haro</nombreApellido> <!-- Elementos hijos -->
    <edad>30</edad>
    <empresa>OpenAI</empresa>
  </empleado>
</empleados>
```

Para leer XML se usa un **parser**. Los dos más habituales:

| | **DOM** | **SAX** |
|---|---------|---------|
| Funcionamiento | Carga **todo el documento en memoria** como un árbol de nodos | Lectura **secuencial** que dispara **eventos** |
| Memoria | Más recursos y tiempo | Prácticamente nada |
| Lectura | ✅ | ✅ |
| Escritura | ✅ | ❌ (solo lectura) |
| Visión global del doc. | ✅ | ❌ |

### 5.1 DOM: lectura

Pasos: crear el parser → parsear el fichero (`Document`) → navegar por los nodos (`Element`, `NodeList`).

**a) Obtener el `Document` desde un fichero:**

```java
private static final String RUTA_RESOURCES = "src/main/resources/";

public Document getDocumentFromXML(String nombreFichero) throws Exception {
    // 1. Factoría + analizador (parser) DOM
    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    DocumentBuilder builder = factory.newDocumentBuilder();
    // 2. Parseamos el fichero. Si está mal formado → SAXParseException
    return builder.parse(new File(RUTA_RESOURCES + nombreFichero));
}
```

**b) Convertir un `Element` en un objeto del modelo:**

```java
private Empleado getEmpleadoFromElement(Element elemento) {
    Empleado e = new Empleado();

    // Texto de los elementos hijos: getElementsByTagName(...).item(0).getTextContent()
    String nombre  = elemento.getElementsByTagName("nombreApellido").item(0).getTextContent();
    // getTextContent() devuelve String → convertimos a int
    int edad       = Integer.parseInt(elemento.getElementsByTagName("edad").item(0).getTextContent());
    String empresa = elemento.getElementsByTagName("empresa").item(0).getTextContent();

    // Los ATRIBUTOS se leen con getAttribute("nombre")
    String id      = elemento.getAttribute("identificador");

    e.setIdentificador(id);
    e.setNombreApellido(nombre);
    e.setEdad(edad);
    e.setEmpresa(empresa);
    return e;
}
```

**c) Recorrer varios elementos (`NodeList`):**

```java
public List<Empleado> leerEmpleadosDesdeXML(Element raiz) {
    // 1. Todos los elementos <empleado> que cuelgan de la raíz
    NodeList listaNodos = raiz.getElementsByTagName("empleado");
    // 2. Colección donde guardaremos los objetos
    List<Empleado> empleados = new ArrayList<>();
    // 3. Recorremos la lista de nodos
    for (int i = 0; i < listaNodos.getLength(); i++) {
        Element elementoEmpleado = (Element) listaNodos.item(i);   // Node → Element
        // 4. Convertimos el elemento en un objeto Empleado
        // 5. ...y lo añadimos a la colección
        empleados.add(getEmpleadoFromElement(elementoEmpleado));
    }
    return empleados;
}
```

**d) Uso desde el `main`:**

```java
Document doc = getDocumentFromXML("empleados.xml");
Element raiz = doc.getDocumentElement();                  // Elemento raíz: <empleados>
List<Empleado> empleados = leerEmpleadosDesdeXML(raiz);
empleados.forEach(System.out::println);
```

### 5.2 DOM: escritura

Pasos: crear un `Document` vacío con su raíz → ir creando elementos y colgándolos de su padre → volcar el `Document` a un fichero con un `Transformer`.

**a) Crear el `Document` vacío con una raíz:**

```java
private Document construyoObjetoDocumento(String nombreRaiz) throws ParserConfigurationException {
    DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
    DocumentBuilder builder = factoria.newDocumentBuilder();
    DOMImplementation implementacion = builder.getDOMImplementation();
    // createDocument(uri, nombreRaiz, docType)
    //   uri     → null: no está validado por ningún espacio de nombres
    //   docType → null: no se asocia ningún DTD
    return implementacion.createDocument(null, nombreRaiz, null);
}
```

**b) Crear un elemento con texto y colgarlo de su padre:**

```java
private Element creaElemento(String nombreElemento, String valorElemento,
                             Element padre, Document documento) {
    Element elemento = documento.createElement(nombreElemento);   // <nombreElemento/>
    padre.appendChild(elemento);                                  // Lo cuelgo de su padre
    if (valorElemento != null) {                                  // Si es contenedor (sin texto) no se añade
        Text texto = documento.createTextNode(valorElemento);     // Nodo de texto
        elemento.appendChild(texto);                              // Cargo el elemento con el valor
    }
    return elemento;
}
```

**c) Añadir un empleado al documento:**

```java
private void agregaEmpleadoADocumento(Document documento, Element padre, Empleado e) {
    // Cada propiedad del modelo → un elemento hijo
    creaElemento("nombreApellido", e.getNombreApellido(), padre, documento);
    creaElemento("edad", Integer.toString(e.getEdad()), padre, documento);
    creaElemento("empresa", e.getEmpresa(), padre, documento);
    // El identificador lo guardamos como ATRIBUTO de la etiqueta <empleado>
    padre.setAttribute("identificador", e.getIdentificador());
}
```

**d) Volcar el `Document` a un fichero:**

```java
private void escribeDocumentoEnFichero(Document documento, String nombreFichero)
        throws TransformerException {
    TransformerFactory transformerFactory = TransformerFactory.newInstance();
    Transformer transformer = transformerFactory.newTransformer();

    DOMSource source = new DOMSource(documento);                            // Origen: el árbol DOM
    StreamResult resultado = new StreamResult(new File(RUTA_RESOURCES + nombreFichero)); // Destino
    transformer.transform(source, resultado);                               // Escribe el XML
}
```

**e) Escribir una lista de empleados:**

```java
public void escribeEmpleadosEnXML(String nombreFichero, List<Empleado> empleados) {
    try {
        // 1. DOM cuya raíz es <empleados>
        Document documento = construyoObjetoDocumento("empleados");

        // 2. Por cada empleado: creo su <empleado> bajo la raíz y relleno sus hijos
        for (Empleado e : empleados) {
            Element elemento = creaElemento("empleado", null,
                                            documento.getDocumentElement(), documento);
            agregaEmpleadoADocumento(documento, elemento, e);
        }

        // 3. Escribo el DOM en el fichero
        escribeDocumentoEnFichero(documento, nombreFichero);

    } catch (ParserConfigurationException | TransformerException e1) {
        logger.error(e1.getMessage());
    }
}
```

### 5.3 SAX: lectura

SAX es un parser **solo de lectura**: recorre el fichero secuencialmente y **dispara eventos**; tú decides qué hacer en cada uno sobrescribiendo métodos de `DefaultHandler`.

| Evento | Cuándo se dispara |
|--------|-------------------|
| `startDocument()` / `endDocument()` | Inicio / fin del documento |
| `startElement()` / `endElement()` | Etiqueta de apertura / cierre |
| `characters()` | Texto entre etiquetas |

```java
public class ManejoFicherosXMLSAXEmpleados extends DefaultHandler {

    private List<Empleado> empleados;   // Resultado de la lectura
    private Empleado empleado;          // Empleado que se está construyendo
    private StringBuilder buffer;       // Acumula el texto de la etiqueta actual

    public ManejoFicherosXMLSAXEmpleados() {
        super();
        empleados = new ArrayList<>();
        buffer = new StringBuilder();
    }

    // Método "de entrada": lanza la lectura y devuelve la lista
    public List<Empleado> getEmpleadosFromXML(String nombreFichero) {
        try {
            File fichero = new File(RUTA_RESOURCES + nombreFichero);
            SAXParser parseador = creoParseadorSAX();
            parseador.parse(fichero, this);   // 'this' es el handler que recibe los eventos
        } catch (SAXException | IOException | ParserConfigurationException e) {
            logger.error(e.getMessage());
        }
        return empleados;
    }

    // Crea el parser SAX a partir de su factoría
    public SAXParser creoParseadorSAX() throws ParserConfigurationException, SAXException {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        return saxParserFactory.newSAXParser();
    }

    @Override
    public void startDocument() throws SAXException {
        logger.debug("Empezando a recorrer el documento..");
    }

    @Override
    public void endDocument() throws SAXException {
        logger.debug("Ya he recorrido todo el documento..");
    }

    // Se ejecuta al ENCONTRAR UNA ETIQUETA DE APERTURA
    @Override
    public void startElement(String uri, String localName, String qName,
                             org.xml.sax.Attributes atributos) throws SAXException {
        switch (qName) {                       // qName = nombre de la etiqueta
            case "empleado":
                empleado = new Empleado();     // Empieza un nuevo empleado
                empleados.add(empleado);       // Lo añadimos ya a la lista
                // Los atributos llegan en este evento
                empleado.setIdentificador(atributos.getValue("identificador"));
                break;
            case "nombreApellido":
            case "edad":
            case "empresa":
                buffer.delete(0, buffer.length());   // Vaciamos el buffer para el nuevo texto
                break;
        }
    }

    // Se ejecuta al ENCONTRAR TEXTO entre etiquetas
    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        buffer.append(ch, start, length);      // Acumulamos el texto en el buffer
    }

    // Se ejecuta al ENCONTRAR UNA ETIQUETA DE CIERRE
    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        // Ya tenemos el texto completo del elemento en el buffer
        switch (qName) {
            case "nombreApellido":
                empleado.setNombreApellido(buffer.toString());
                break;
            case "edad":
                empleado.setEdad(Integer.parseInt(buffer.toString()));
                break;
            case "empresa":
                empleado.setEmpresa(buffer.toString());
                break;
        }
    }

    public List<Empleado> getEmpleados() { return empleados; }
}
```

> 💡 En `startElement` hay que contemplar todas las etiquetas aunque no las queramos en el modelo; en `endElement` solo las que queramos guardar.

---

## 6. Tabla resumen

| Formato | Lectura | Escritura | Notas clave |
|---------|---------|-----------|-------------|
| **TXT** | `FileReader` + `Scanner` (`next`, `nextLine`, `nextDouble`) | `FileWriter` + `PrintWriter` (`println`, `printf`) | `useLocale(Locale.ENGLISH)`; cerrar el flujo (`close()`); `FileWriter(ruta, true)` para *append* |
| **CSV** | `Scanner.nextLine()` + `split(",")` + `trim()` | `PrintWriter` separando campos con `,` | `Double.parseDouble` no depende del locale; las líneas pueden tener distinto nº de campos |
| **JSON** | `gson.fromJson(reader, Clase.class)` (`Clase[].class` para arrays) | `gson.toJson(objeto)` + `FileWriter.write()` | Atributos con el mismo nombre que las propiedades; `GsonBuilder().setPrettyPrinting()` |
| **XML (DOM)** | `DocumentBuilder.parse()` + `getElementsByTagName()` + `getAttribute()` | `createDocument` + `createElement` + `Transformer` | Carga todo en memoria; permite leer y escribir |
| **XML (SAX)** | `SAXParser.parse(fichero, handler)` + `DefaultHandler` | ❌ No permite escribir | Muy poca memoria; basado en eventos |
