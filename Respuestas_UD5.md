# UD5 · Clases y objetos: enunciados y respuestas

Respuestas de repaso elaboradas a partir del PDF **UD5 Porfolio**. Los enunciados se resumen conservando lo que pide cada actividad. En los ejercicios de programación, la respuesta describe una solución válida y añade código cuando ayuda a entenderla. Revisa y adapta cada solución antes de presentarla como trabajo propio.

## Ejercicio 1 · Identificando objetos

**Enunciado.** Para un centro educativo, propón clases para Alumno, Profesor, Aula y Libro de biblioteca. Da al menos cuatro atributos y tres métodos para cada una, e indica qué datos podrían cambiar durante la ejecución.

**Respuesta.** Una propuesta sencilla:

| Clase | Atributos | Métodos |
|---|---|---|
| Alumno | nombre, edad, curso, expediente | estudiar(), matricularse(), mostrarDatos() |
| Profesor | nombre, especialidad, departamento, email | impartirClase(), corregir(), mostrarDatos() |
| Aula | número, capacidad, planta, ocupada | abrir(), cerrar(), reservar() |
| Libro | título, autor, ISBN, disponible | prestar(), devolver(), mostrarDatos() |

Pueden cambiar la edad, el curso, el departamento si se reasigna, la ocupación del aula y la disponibilidad del libro. El número de aula y el ISBN normalmente permanecen fijos.

## Ejercicio 2 · ¿Clase u objeto?

**Enunciado.** Clasifica Coche, mi Seat Ibiza, Persona, el alumno Juan Pérez, CuentaBancaria, una cuenta cuyo IBAN termina en 1234, Producto y el producto P001.

**Respuesta.** Son clases los nombres generales: Coche, Persona, CuentaBancaria y Producto. Son objetos los ejemplares concretos: mi Seat Ibiza, Juan Pérez, la cuenta indicada por IBAN y el producto con código P001.

## Ejercicio 3 · Estado y comportamiento

**Enunciado.** Para una cuenta bancaria con número, titular, saldo y tipo, identifica clase, atributos y métodos; explica cuáles cambian su estado y da dos estados posibles.

**Respuesta.** La clase es `CuentaBancaria`. Sus atributos son númeroCuenta, titular, saldo y tipoCuenta. Sus métodos pueden ser ingresar(cantidad), retirar(cantidad), consultarSaldo() y mostrarTitular(). Ingresar y retirar modifican el saldo; consultar y mostrar solo lo leen. Dos estados posibles son saldo 0 € y saldo 250 €.

## Ejercicio 4 · Analizando una clase Java

**Enunciado.** Analiza la clase `Lampara`, con `String color`, `boolean encendida`, y los métodos `encender()` y `apagar()`.

**Respuesta.** La clase se llama `Lampara`; tiene dos atributos (`color` y `encendida`) y dos métodos. `encender()` asigna `true` a `encendida`; `apagar()` le asigna `false`. Después de apagarla vale `false`. Una lámpara blanca encendida tiene `color = "blanco"` y `encendida = true`.

## Ejercicio 5 · Diseña tu propia clase

**Enunciado.** Crea la estructura de `Videojuego` con título, plataforma, año, precio y disponibilidad, más los métodos de mostrar información, cambiar precio y marcar disponibilidad.

**Respuesta.** Una solución básica:

```java
class Videojuego {
    String titulo;
    String plataforma;
    int anio;
    double precio;
    boolean disponible;

    void mostrarInformacion() {
        System.out.println(titulo + " - " + plataforma + " (" + anio + ")");
        System.out.println("Precio: " + precio + " €, disponible: " + disponible);
    }

    void cambiarPrecio(double nuevoPrecio) { precio = nuevoPrecio; }
    void marcarDisponible() { disponible = true; }
    void marcarNoDisponible() { disponible = false; }
}
```

## Ejercicio 6 · Ampliación: sistema de reservas

**Enunciado.** Diseña clases para reservar habitaciones, liberarlas, consultar disponibilidad y calcular el coste; añade atributos, métodos, UML y explica qué cambia al reservar.

**Respuesta.** `Habitacion` puede guardar numero, tipo, precioNoche y ocupada. Métodos: reservar(), liberar(), consultarDisponibilidad() y calcularPrecio(noches). `Reserva` puede guardar habitación y número de noches. Al reservar cambia `ocupada` a `true`; al liberar vuelve a `false`. UML simplificado: `Habitacion(numero, tipo, precioNoche, ocupada)` con esos cuatro métodos públicos.

## Ejercicio 7 · Clase Temperatura

**Enunciado.** Crea `Temperatura` con celsius y unidad; muestra la temperatura, indica si es negativa y convierte a Fahrenheit.

**Respuesta.** La conversión es `F = C * 9 / 5 + 32`:

```java
class Temperatura {
    double celsius;
    String unidad;
    void mostrarTemperatura() { System.out.println(celsius + " " + unidad); }
    boolean esTemperaturaNegativa() { return celsius < 0; }
    double convertirAFahrenheit() { return celsius * 9 / 5 + 32; }
}
```

## Ejercicio 8 · Clase Libro

**Enunciado.** Representa un libro con título, autor, páginas y precio. Muestra datos, determina si supera 300 páginas y aplica un descuento.

**Respuesta.** `esLibroExtenso()` devuelve `numeroPaginas > 300`. Para descontar un porcentaje: `precio -= precio * porcentaje / 100`. Conviene aceptar porcentajes entre 0 y 100.

## Ejercicio 9 · Clase CuentaBancaria

**Enunciado.** Crea una cuenta con titular, número y saldo. Implementa mostrarSaldo, ingresar, retirar y tieneSaldo.

**Respuesta.** `ingresar(cantidad)` suma al saldo; `retirar(cantidad)` solo resta si `tieneSaldo(cantidad)` es verdadero. Para esta primera versión el enunciado no exige validar cantidades positivas, aunque sería una mejora.

## Ejercicio 10 · Clase Rectangulo

**Enunciado.** Con base y altura, calcula área y perímetro, determina si es cuadrado y muestra los datos.

**Respuesta.** Área: `base * altura`. Perímetro: `2 * (base + altura)`. Es cuadrado cuando `base == altura`. Si las medidas son decimales, se puede comparar con una tolerancia en vez de `==`.

## Ejercicio 11 · Clase Producto

**Enunciado.** Crea Producto con nombre, precio, stock y categoría. Muestra sus datos, calcula el valor del stock, actualiza unidades, comprueba existencias y aplica descuentos.

**Respuesta.** El valor del stock es `precio * stock`; `tieneStock()` devuelve `stock > 0`. `actualizarStock(cantidad)` suma la cantidad, que puede ser negativa para una venta, siempre que el resultado no quede por debajo de cero. El descuento se calcula como en el ejercicio 8.

## Ejercicio 12 · Ampliación: clase ReservaHotel

**Enunciado.** Guarda cliente, noches, precio por noche y descuento. Calcula el precio antes/después del descuento, indica si supera siete noches y muestra una factura. Más de siete noches reciben un 10 %.

**Respuesta.** Precio base: `numeroNoches * precioNoche`. Si `numeroNoches > 7`, el final es `base * 0.90`; en caso contrario es `base`. `esEstanciaLarga()` devuelve `numeroNoches > 7`.

## Ejercicio 13 · Mi primera instancia

**Enunciado.** Usa la clase Persona dada para crear una persona llamada Laura, de 22 años, llamar a saludar y mostrar la edad.

**Respuesta.** En `main`: `Persona persona = new Persona(); persona.nombre = "Laura"; persona.edad = 22; persona.saludar(); System.out.println(persona.edad);`. La clase dada no encapsula aún sus atributos.

## Ejercicio 14 · Varios objetos de una misma clase

**Enunciado.** Crea tres productos, muestra sus datos, aumenta en cinco el stock del segundo y vuelve a mostrarlo.

**Respuesta.** Se crean tres instancias distintas con `new Producto()`. Cambiar `p2.stock` solo cambia el segundo objeto porque cada instancia tiene su propio campo `stock`; `p1`, `p2` y `p3` son referencias a objetos diferentes.

## Ejercicio 15 · Una cuenta bancaria

**Enunciado.** Crea dos cuentas, ingresa 100 € en la primera, retira 50 € de la segunda, muestra ambos saldos y prueba una retirada superior al saldo.

**Respuesta.** Las operaciones se hacen llamando a los métodos sobre cada variable. Si los saldos iniciales son 200 € y 80 €, terminan en 300 € y 30 €. Una retirada superior al saldo debe rechazarse y dejar el saldo sin cambios.

## Ejercicio 16 · ¿Qué sucede con las referencias?

**Enunciado.** Se crea `persona1`, se asigna a `persona2` y se cambian nombre y edad mediante `persona2`. Indica objetos, referencias, salida y efecto de cambiar la edad desde `persona1`.

**Respuesta.** Hay un objeto `Persona` y dos variables de referencia. Ambas apuntan al mismo objeto. Se muestra `María` y `25`, porque las asignaciones mediante `persona2` cambian ese único objeto. Si se ejecuta `persona1.edad = 30`, al consultar `persona2.edad` también se verá 30.

## Ejercicio 17 · Trabajando con objetos de Java

**Enunciado.** Pide nombre y máximo con Scanner, crea Random, genera un entero de 0 a máximo incluido y muestra el nombre y el resultado.

**Respuesta.** La llamada correcta es `generador.nextInt(maximo + 1)`. Se debe comprobar que `maximo >= 0`, porque el límite de `nextInt` debe ser positivo. Se necesitan `import java.util.Scanner;` y `import java.util.Random;`.

## Ejercicio 18 · Ampliación: referencias y null

**Enunciado.** Analiza el código que crea a Carlos, asigna `persona1` a `persona2`, crea a Lucía, reasigna `persona2` a `persona3` y cambia ese objeto a Marta.

**Respuesta.** Se crean dos objetos y hay tres variables de referencia. Al final `persona2` y `persona3` apuntan al objeto que contiene Marta; `persona1` apunta al objeto que contiene Carlos. Se imprime Carlos, Marta y Marta. Ningún objeto queda sin referencia: ambos siguen siendo accesibles. Si se asignara `null` a una referencia, esa variable dejaría de apuntar a su objeto; solo quedaría inaccesible si ninguna otra referencia lo apuntase.

## Ejercicio 19 · Primer constructor

**Enunciado.** Crea Persona con nombre y edad, inicializa esos datos mediante constructor y muestra Ana (20) y Luis (25).

**Respuesta.** Constructor: `Persona(String nombre, int edad) { this.nombre = nombre; this.edad = edad; }`. En `main` se crean `new Persona("Ana", 20)` y `new Persona("Luis", 25)`. `this` distingue el atributo del parámetro.

## Ejercicio 20 · Utilización de this

**Enunciado.** Crea Producto con nombre, precio y stock; el constructor recibe parámetros con los mismos nombres. Crea y muestra tres objetos.

**Respuesta.** En el constructor se asigna `this.nombre = nombre; this.precio = precio; this.stock = stock;`. Cada llamada a `new Producto(...)` crea un objeto con sus propios valores.

## Ejercicio 21 · Constructores sobrecargados

**Enunciado.** Crea Libro con título, autor y páginas. Un constructor recibe título/autor y asigna 100 páginas; otro recibe los tres valores.

**Respuesta.** Son dos constructores distintos por su lista de parámetros. El primero puede delegar: `this(titulo, autor, 100);`. El segundo asigna los tres atributos. Así se evita duplicar la inicialización.

## Ejercicio 22 · Constructor sin parámetros y con parámetros

**Enunciado.** Crea Coche con marca, modelo y velocidad. Añade constructor por defecto (Desconocida, Sin modelo, 0) y otro con marca/modelo, también a velocidad 0.

**Respuesta.** Los constructores producen dos formas válidas de crear un coche. El constructor con parámetros puede llamar a `this(marca, modelo, 0)` si también se añade una versión de tres parámetros.

## Ejercicio 23 · Inicialización y validación de datos

**Enunciado.** El constructor de CuentaBancaria debe sustituir un titular vacío por “Titular desconocido” y un saldo negativo por 0. Prueba datos correctos e incorrectos.

**Respuesta.** Validar dentro del constructor garantiza que ningún objeto empieza en un estado inválido. Por ejemplo: `this.titular = titular == null || titular.isBlank() ? "Titular desconocido" : titular; this.saldo = saldo < 0 ? 0 : saldo;`.

## Ejercicio 24 · Reto: reserva de hotel

**Enunciado.** Crea ReservaHotel con cliente, noches y precio. Añade constructores: solo cliente (1 noche, 50 €), cliente/noches (50 €) y los tres datos. Calcula y muestra el total.

**Respuesta.** Usa sobrecarga. Los dos primeros constructores pueden delegar al tercero con `this(nombreCliente, 1, 50)` y `this(nombreCliente, numeroNoches, 50)`. El total es `numeroNoches * precioNoche`.

## Ejercicio 25 · Encapsulando una persona

**Enunciado.** Persona tiene nombre y edad privados; añade constructor, getters, setters y evita edad negativa. Prueba dos personas y una edad no válida.

**Respuesta.** El setter de edad solo asigna cuando `edad >= 0`; si no, conserva el valor anterior. No se accede directamente al atributo desde fuera: se usan `getEdad()` y `setEdad(...)`.

## Ejercicio 26 · Producto con precio controlado

**Enunciado.** Producto tiene nombre, precio y stock privados; valida que precio y stock no sean negativos, calcula el valor del stock y prueba una asignación de precio negativa.

**Respuesta.** `calcularValorStock()` devuelve `precio * stock`. El setter del precio y el del stock rechazan números negativos, manteniendo el valor previo. Para el nombre, se puede rechazar `null` o texto vacío.

## Ejercicio 27 · Cuenta bancaria protegida

**Enunciado.** Implementa CuentaBancaria encapsulada; permite ingresar/retirar solo cantidades positivas, no sobregirar y no ofrecer setter de saldo.

**Respuesta.** El saldo solo cambia en `ingresar` y `retirar`. Ingresar acepta `cantidad > 0`; retirar acepta `cantidad > 0 && cantidad <= saldo`. Así se protege la regla bancaria y se impiden valores incoherentes.

## Ejercicio 28 · Clase Alumno

**Enunciado.** Implementa Alumno con nombre, nota y edad privados; constructor, getters/setters, aprobado desde 5, mostrar información y validaciones de nombre, nota 0–10 y edad no negativa.

**Respuesta.** Valida tanto al crear como al modificar: no se debe poder introducir después un dato inválido. El método `estaAprobado()` devuelve `nota >= 5`. Para un valor rechazado, el setter conserva el anterior y comunica el error. Un alumno con nota 7 está aprobado; con 4,9 no.

## Ejercicio 29 · Reto: gestión de entradas de cine

**Enunciado.** Implementa EntradaCine con película, fila, asiento, precio y estado de venta. Valida fila/asiento positivos y precio no negativo; vender y cancelar controlan el estado sin setter público. Evita ventas duplicadas.

**Respuesta.** `vender()` solo cambia `vendida` a `true` si todavía era `false`; si ya estaba vendida, informa y conserva el estado. `cancelarVenta()` devuelve a `false` solo una venta existente. El constructor rechaza fila/asiento no positivos y precio negativo. `vendida` debe ser `private`.

## Ejercicio 30 · Calculadora estática

**Enunciado.** Crea métodos estáticos para sumar, restar, multiplicar y dividir. Prueba operaciones desde main y controla la división por cero.

**Respuesta.** Se invocan como `Calculadora.sumar(2, 3)`, sin crear una Calculadora. Antes de dividir, comprueba `b != 0`; si vale cero, comunica el error de forma clara (por ejemplo, lanzando `IllegalArgumentException`).

## Ejercicio 31 · Conversor de temperaturas

**Enunciado.** Crea métodos estáticos para Celsius/Fahrenheit y solicita Celsius para mostrar sus equivalencias.

**Respuesta.** `F = C * 9 / 5 + 32` y `C = (F - 32) * 5 / 9` y `K = C + 273.15`. El main pide Celsius y llama a los tres métodos con `ConversorTemperaturas.metodo(valor)`, sin crear objetos.

## Ejercicio 32 · Utilidades matemáticas

**Enunciado.** Crea operaciones estáticas para área de círculo, número par y número mayor; pruébalas desde otra clase.

**Respuesta.** `esPar(n)` devuelve `n % 2 == 0`; `esPositivo(n)`, `n > 0`; `esMultiplo(n, d)`, `d != 0 && n % d == 0` (si d es cero, se informa o devuelve false); `mayor(a, b)` devuelve el mayor. La clase de prueba solicita dos enteros y muestra el resultado de las cuatro llamadas.

## Ejercicio 33 · Métodos de instancia y estáticos

**Enunciado.** En Rectangulo, calcula área y perímetro como métodos de instancia y ofrece un método estático para calcular el área con dos medidas.

**Respuesta.** `calcularArea()` usa los atributos del rectángulo actual; se llama como `rectangulo.calcularArea()`. El método estático recibe base y altura y se llama como `Rectangulo.calcularArea(base, altura)`. Devuelve `base * altura`.

## Ejercicio 34 · Reto: biblioteca de utilidades

**Enunciado.** Crea métodos estáticos para par/impar, primo, factorial y mayor de dos números; pruébalos desde main.

**Respuesta.** Un primo es un entero mayor que 1 sin divisores hasta su raíz cuadrada. El factorial multiplica desde 1 hasta n y `0! = 1`; rechaza negativos. La potencia repite la multiplicación base por sí misma exponente veces y rechaza exponentes negativos. Para un entero aleatorio inclusivo entre mínimo y máximo se usa `random.nextInt(maximo - minimo + 1) + minimo`; primero se valida `minimo <= maximo`. Los métodos devuelven resultados, no imprimen dentro de la biblioteca.

## Ejercicio 35 · Atributo estático compartido

**Enunciado.** Cada Alumno tiene nombre y nota, pero comparte un contador de alumnos; incrementa al construir y muestra el total con método estático.

**Respuesta.** Declara `private static int totalAlumnos;`. El constructor lo incrementa. `public static int getTotalAlumnos()` lo devuelve. Al ser compartido, el contador no pertenece a un alumno concreto.

## Ejercicio 36 · Contador de visitas

**Enunciado.** Crea PáginaWeb con dirección y contador de visitas; cada visita incrementa el suyo. Añade `getVisitas()` y explica por qué es estático.

**Respuesta.** `titulo` es atributo de instancia y `visitas` es estático y compartido. Cada llamada a `visitar()` incrementa el contador compartido. `getVisitas()` es estático y permite consultar el total sin elegir una página. Si se visitan varias páginas un total de siete veces, el resultado es 7.

## Ejercicio 37 · Contador de objetos

**Enunciado.** Crea Coche con marca y modelo, cuenta estática de coches creados, método de instancia de información y método estático del total. Prueba cinco coches.

**Respuesta.** El constructor incrementa una única variable compartida:

```java
class Coche {
    private String marca, modelo;
    private static int totalCoches;
    Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        totalCoches++;
    }
    void mostrarInformacion() { System.out.println(marca + " " + modelo); }
    static void mostrarTotalCoches() { System.out.println(totalCoches); }
}
```

Tras construir cinco, el total esperado es 5.

## Ejercicio 38 · Constantes compartidas

**Enunciado.** Declara IVA=0,21, DESCUENTO=0,10 y MAX_PRODUCTOS=50 con `static final`; calcula precio con IVA y con descuento usando el nombre de la clase.

**Respuesta.** `static` comparte el valor entre toda la clase; `final` impide reasignarlo. Se escriben `static final double IVA = 0.21;`, `DESCUENTO = 0.10` y `static final int MAX_PRODUCTOS = 50;`. Para precio 100 €, con IVA da 121 €; el descuento del 10 % sobre 100 € deja 90 €. Son cálculos independientes salvo que el enunciado indique aplicar ambos seguidos.

## Ejercicio 39 · Reto: sistema de identificación de usuarios

**Enunciado.** Usuario recibe nombre, genera un id único con un contador estático y ofrece métodos de información y total. Crea cinco y estudia qué implica reiniciar el contador.

**Respuesta.** Al construir, incrementa primero el contador y asigna ese número a `id`. Así se obtienen ids 1, 2, 3, 4 y 5. Reiniciar el contador mientras existen usuarios puede causar ids repetidos en objetos nuevos; solo sería seguro si se garantiza un contexto nuevo sin colisiones.

## Ejercicio 40 · Organizando una aplicación por paquetes

**Enunciado.** Crea GestionAcademica con paquetes `modelo`, `utilidades` y `principal`; implementa Alumno, CalculadoraNotas y Principal, que crea tres alumnos y muestra notas/aprobados.

**Respuesta.** La estructura es `gestionacademica.modelo.Alumno`, `gestionacademica.utilidades.CalculadoraNotas` y `gestionacademica.principal.Principal`. Cada archivo declara su `package` al principio. `Principal` importa Alumno y CalculadoraNotas. Los métodos estáticos pedidos son `esAprobado(nota)` y `calcularMedia(nota1, nota2)`.

## Ejercicio 41 · Utilizando paquetes de Java

**Enunciado.** Pide cinco enteros con Scanner, guárdalos en ArrayList, muéstralos, genera un aleatorio 1–10 y comprueba si aparece.

**Respuesta.** Se importan `java.util.Scanner`, `java.util.Random` y `java.util.ArrayList`. La lista se declara `ArrayList<Integer> numeros = new ArrayList<>();`. Para generar 1 a 10 incluido: `random.nextInt(10) + 1`. Se busca con `numeros.contains(aleatorio)`.

## Ejercicio 42 · Biblioteca de utilidades

**Enunciado.** Organiza Operaciones y Conversiones en el paquete `matematicas`; implementa métodos públicos estáticos de primos, factorial, potencia, mayor y conversiones; prueba desde Principal.

**Respuesta.** `esPrimo` devuelve falso para menores que 2 y prueba divisores hasta la raíz cuadrada. `factorial` devuelve 1 para 0 y rechaza negativos. `potencia` multiplica base por sí misma exponente veces y debe definir qué hacer con exponentes negativos. `mayor` compara ambos. Conversiones: Fahrenheit `C * 9 / 5 + 32`, millas `km / 1.60934`, céntimos `euros * 100`.

## Ejercicio 43 · Incorporando una biblioteca externa

**Enunciado.** En un proyecto Ant/NetBeans, añade el JAR que proporciona el profesor, inspecciona sus clases, importa una, crea un objeto si se puede y usa dos métodos. Entrega proyecto y captura de biblioteca.

**Respuesta.** El nombre del paquete y los métodos dependen del JAR real, así que no se deben inventar. Añade el JAR a Libraries, inspecciónalo en el IDE, copia los nombres reales de paquete/clase, importa la clase y consulta su constructor y métodos públicos. Prueba dos métodos y guarda la captura auténtica del IDE.

## Ejercicio 44 · Reto: crear una biblioteca propia

**Enunciado.** Crea BibliotecaUtilidades con clases Numeros, Texto y Validaciones en sus paquetes; genera un JAR y úsalo desde AplicacionPrueba sin copiar el código fuente.

**Respuesta.** Organiza `bibliotecautilidades.numeros.Numeros`, `.texto.Texto` y `.validaciones.Validaciones`. Declara públicos los métodos solicitados y documenta entradas inválidas: por ejemplo factorial negativo y rango con mínimo mayor que máximo. Compila la biblioteca, empaquétala como JAR, añádela al segundo proyecto e importa las tres clases. La aplicación de prueba debe invocar al menos dos métodos por clase desde el JAR.

## Ejercicio 45 · Días de la semana

**Enunciado.** Declara `DiaSemana` con siete días, asigna SABADO, muéstralo e indica mediante switch si es laborable o fin de semana.

**Respuesta.** `enum DiaSemana { LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO }`. Con `switch`, sábado y domingo son fin de semana; el resto son laborables. La variable conserva un valor del tipo `DiaSemana`, no una cadena libre.

## Ejercicio 46 · Semáforo

**Enunciado.** Define ColorSemaforo (ROJO, AMARILLO, VERDE), pide 1–3 y muestra detenerse, precaución o continuar sin guardar el color como texto.

**Respuesta.** Usa `enum ColorSemaforo { ROJO, AMARILLO, VERDE }`. Un `switch` sobre la opción asigna el enum. Comprueba que la entrada sea 1, 2 o 3; para otros valores muestra aviso y no asigna un color.

## Ejercicio 47 · Recorrer los valores de un enum

**Enunciado.** Crea Talla (XS, S, M, L, XL, XXL), muestra values() y ordinal(), convierte una talla con valueOf y controla valores inexistentes.

**Respuesta.** Recorre `Talla.values()` e imprime cada valor y `ordinal()`. `Talla.valueOf(entrada.toUpperCase())` convierte una entrada exacta. Rodea la conversión con `try/catch (IllegalArgumentException)` y comunica que la talla no existe.

## Ejercicio 48 · Estados de un pedido

**Enunciado.** Define EstadoPedido y una clase Pedido con número/estado, constructor, cambio de estado, información y un main de prueba.

**Respuesta.** `estado` debe ser `EstadoPedido`, nunca String. El constructor recibe número y estado inicial. `cambiarEstado(EstadoPedido nuevoEstado)` actualiza el campo; `mostrarInformacion()` imprime número y estado. Se prueban, por ejemplo, transiciones de PENDIENTE a PAGADO y luego ENVIADO.

## Ejercicio 49 · Aplicación de ciclismo: niveles de dificultad

**Enunciado.** Crea NivelRuta con dificultad y kilómetros máximos por nivel; implementa getters, clase Ruta y comprueba si los kilómetros son adecuados.

**Respuesta.** Cada constante enum guarda sus datos, por ejemplo `FACIL(1, 20)`, `MODERADA(2, 40)`, `DIFICIL(3, 70)` y `EXTREMA(4, 120)`. `Ruta.esAdecuada()` compara sus kilómetros con `nivel.getKilometrosMaximos()`. Recorre `NivelRuta.values()` para el reto adicional.

## Ejercicio 50 · Interpretar un diagrama UML

**Enunciado.** Lee el diagrama Producto con nombre, precio, stock, constructor, getters, vender(cantidad): boolean y reponer(cantidad): void.

**Respuesta.** Clase: Producto. Tiene tres atributos, todos privados por el signo `-`. Hay cuatro métodos (`getNombre`, `getPrecio`, `vender` y `reponer`) y, además, un constructor. El constructor recibe String, double e int. `vender` devuelve boolean. `reponer` recibe un int y devuelve void.

## Ejercicio 51 · Del código al diagrama UML

**Enunciado.** Representa CuentaBancaria con titular/saldo privados, constructor, getters, ingresar y retirar; refleja atributos, visibilidad, tipos y retornos.

**Respuesta.** UML:

```text
CuentaBancaria
------------------------------
- titular: String
- saldo: double
------------------------------
+ CuentaBancaria(titular: String, saldo: double)
+ getTitular(): String
+ getSaldo(): double
+ ingresar(cantidad: double): void
+ retirar(cantidad: double): boolean
```

El retorno boolean de retirar indica si pudo completarse la operación. Los atributos permanecen privados.

## Ejercicio 52 · Diseñar una relación entre clases

**Enunciado.** Modela Alumno y Curso, indica atributos, asociación y multiplicidad; implementa una primera versión en la que Alumno guarda una referencia a Curso.

**Respuesta.** Clases básicas: `Alumno(nombre, edad)` y `Curso(nombre, codigo)`. La asociación es “Alumno está matriculado en Curso”. En esta primera versión cada alumno tiene 0..1 curso referenciado; un curso puede tener 0..* alumnos. `Alumno` guarda `private Curso curso;` y lo recibe o asigna mediante constructor/método. Si la actividad real de clase requiere una única dirección distinta, se debe seguir ese criterio.

## Ejercicio 53 · Aplicación de gestión de biblioteca

**Enunciado.** Diseña Libro, Socio y Prestamo con sus datos; representa relaciones y multiplicidades, decide quién controla el préstamo e implementa las tres clases.

**Respuesta.** Libro tiene título, autor, ISBN y disponibilidad; Socio, nombre, número y DNI; Prestamo, fechas, libro y socio. Cada préstamo enlaza con un libro y un socio; un socio y un libro pueden aparecer en muchos préstamos a lo largo del tiempo. La operación de prestar puede controlarla una clase Biblioteca, que verifica disponibilidad, crea el préstamo y cambia el estado del libro. Esto evita que el libro acepte dos préstamos simultáneos.

## Ejercicio 54 · Reto: sistema de gestión de un centro educativo

**Enunciado.** Modela Profesor, Alumno, Asignatura y Matrícula; representa relaciones/multiplicidades, dibuja UML e implementa las clases principales. La ampliación convierte Matrícula en clase con fecha y nota.

**Respuesta.** Un profesor puede impartir varias asignaturas; cada asignatura tiene un profesor responsable. Alumno y Asignatura se relacionan muchos a muchos: cada alumno cursa varias asignaturas y cada asignatura tiene varios alumnos. La clase Matrícula representa esa relación y guarda fecha/nota. En UML, Alumno 1 — 0..* Matrícula, Asignatura 1 — 0..* Matrícula; Profesor 1 — 0..* Asignatura. La matrícula evita guardar la misma relación muchas veces y permite registrar datos propios.

---

**Importante.** Las explicaciones de ejecución deben corresponder a pruebas realizadas en el IDE. Este documento no sustituye capturas de ejecución ni afirma que se hayan ejecutado aquí todos los programas.
