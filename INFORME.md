# Informe — Taller práctico: Layouts en Android Studio

**Estudiante:** David León · Ingeniería en Ciencias Computacionales · UTPL
**Proyecto base:** `Taller2_Bim2`, el proyecto desarrollado en clase (Jetpack Compose)
**Repositorio:** https://github.com/dlleon2/taller-pr-ctico-layouts-en-android-studio_david-leon
**Entorno de prueba:** Android Studio Rabbit 3 · emulador *Medium Phone API 37*

## 1. Estructura del proyecto

La botonera principal (`HOME.kt`) tiene un botón por ejercicio. Para navegar se usa el mismo patrón visto en clase: una variable de estado en `MainActivity` decide qué pantalla mostrar. Al presionar un botón se abre `EJERCICIO.kt`, que muestra el layout XML del ejercicio con `AndroidView`, la forma de usar vistas clásicas dentro de Compose. Cada ventana tiene un botón **Regresar** y también responde al botón atrás del sistema.

| Botón | Layout | Archivo |
|---|---|---|
| Ejercicio 1 | LinearLayout · tarjeta de perfil | `res/layout/ejercicio1.xml` |
| Ejercicio 2 | RelativeLayout · tarjeta de noticia | `res/layout/ejercicio2.xml` |
| Ejercicio 3 | ConstraintLayout · login | `res/layout/ejercicio3.xml` |
| Ejercicio 4 | FrameLayout · insignia y banner | `res/layout/ejercicio4.xml` |
| Ejercicio 5 | GridLayout · calculadora | `res/layout/ejercicio5.xml` |

<img src="capturas/00_botonera.jpg" width="250" alt="Botonera principal">

*Figura 1. Botonera principal con una ventana por ejercicio.*

## 2. Desarrollo de las tareas

### Ejercicio 1 · LinearLayout: tarjeta de perfil

<img src="capturas/ej1_linearlayout.jpg" width="250" alt="Ejercicio 1"> <img src="capturas/ej1_weight2.jpg" width="250" alt="Ejercicio 1 con weight 2">

*Figura 2. Izquierda: versión final con tres botones de peso 1. Derecha: prueba con `layout_weight="2"` en Mensaje.*

1. Con `layout_width="0dp"` y `layout_weight="1"`, los botones ocupan exactamente el mismo ancho.
2. **Con `layout_weight="2"` en Mensaje**, ese botón pasa a ocupar el doble que los demás (figura 2, derecha). Con pesos 1 : 2 : 1, el espacio se divide en 4 partes: Mensaje recibe 2/4 (la mitad) y Seguir y Compartir 1/4 cada uno. Con solo dos botones (1 : 2) serían 1/3 y 2/3. El peso no es un tamaño fijo: es la proporción en que el LinearLayout reparte el espacio disponible. En la captura, "Compartir" incluso tuvo que partirse en dos líneas porque le quedó menos ancho.
3. Se agregó el botón **Compartir** con `layout_weight="1"`. Los tres botones quedan iguales, con 1/3 del ancho cada uno.
4. La biografía usa `android:maxLines="3"` y `android:ellipsize="end"`. El texto es más largo a propósito y se corta en la tercera línea con "…".

### Ejercicio 2 · RelativeLayout: tarjeta de noticia

<img src="capturas/ej2_relativelayout.jpg" width="250" alt="Ejercicio 2">

*Figura 3. Tarjeta de noticia con autor y botón alineado al borde inferior de la imagen.*

1. Se agregó `tvAutor` con `layout_below="@id/tvFecha"` y `layout_toEndOf="@id/imgNoticia"`.
2. El botón "Leer más" cambió de `layout_below="@id/imgNoticia"` a `layout_alignBottom="@id/imgNoticia"`. Ahora su borde inferior coincide con el de la imagen y sigue pegado a la derecha con `layout_alignParentEnd`.
3. **¿Qué pasa si se elimina el id de la imagen?** En RelativeLayout cada vista se ubica respecto a otra mediante su id. El título, la fecha, el autor y el botón dependen de `@id/imgNoticia`. Sin ese id, las referencias no se pueden resolver y el proyecto no compila. Si además se quitan esas reglas, las vistas pierden su punto de referencia y RelativeLayout las coloca por defecto en la esquina superior izquierda, todas encimadas sobre la imagen.

### Ejercicio 3 · ConstraintLayout: pantalla de login

<img src="capturas/ej3_constraintlayout.jpg" width="250" alt="Ejercicio 3"> <img src="capturas/ej3_sin_restriccion_start.jpg" width="250" alt="Ejercicio 3 sin restricción">

*Figura 4. Izquierda: login final con CheckBox y botones divididos por la guideline. Derecha: el enlace de registro sin su restricción `Start`.*

<img src="capturas/ej3_horizontal.jpg" width="520" alt="Ejercicio 3 en horizontal">

*Figura 5. El login con el emulador en horizontal.*

1. **Rotación:** en horizontal la altura útil es muy pequeña (figura 5). Con el diseño original (64 dp de margen superior), el botón y el enlace de registro quedaban fuera de la pantalla y no había forma de llegar a ellos. Se redujo el margen superior a 24 dp y el diseño se envolvió en un `ScrollView` para poder desplazarse hasta el final.
2. Se agregó el CheckBox **Recordarme** debajo de la contraseña. La restricción superior de los botones cambió de `etClave` a `cbRecordarme`.
3. Se agregó una `Guideline` vertical con `layout_constraintGuide_percent="0.5"`. **Ingresar** va del borde izquierdo a la guía y **Cancelar** de la guía al borde derecho. Ambos usan ancho `0dp` (*match constraint*), así que cada uno ocupa exactamente la mitad.
4. **Eliminar una restricción horizontal:** se quitó `constraintStart_toStartOf="parent"` del enlace "¿No tienes cuenta? Regístrate" (figura 4, derecha). Antes, el enlace estaba "jalado" desde ambos lados y quedaba centrado. Al perder una de las dos fuerzas, solo queda la restricción `End` y la vista se pega al borde derecho. Si se quitaran ambas restricciones horizontales, la vista no tendría posición en X y se iría a x = 0 (borde izquierdo); Android Studio lo marca como *missing constraints*.

### Ejercicio 4 · FrameLayout: insignia y banner

<img src="capturas/ej4_framelayout.jpg" width="250" alt="Ejercicio 4"> <img src="capturas/ej4_orden_invertido.jpg" width="250" alt="Ejercicio 4 con orden invertido">

*Figura 6. Izquierda: insignia abajo a la derecha y banner. Derecha: el TextView declarado antes que el ImageView.*

1. La insignia pasó de `layout_gravity="top|end"` a `"bottom|end"`, la esquina inferior derecha.
2. **Orden de las vistas:** FrameLayout dibuja sus hijos en el orden del XML, cada uno encima del anterior, así que la última vista declarada queda al frente. Al escribir el TextView antes que el ImageView (figura 6, derecha), la imagen se dibuja después y queda encima: el borde del círculo ahora tapa parte de la insignia. No la cubre por completo porque el ícono es redondo y sus esquinas son transparentes. Con una imagen cuadrada y opaca, la insignia desaparecería.
3. Segundo ejemplo: un banner con imagen de fondo (`match_parent`, `scaleType="centerCrop"`) y un texto centrado encima con `layout_gravity="center"`.

### Ejercicio 5 · GridLayout: calculadora básica

<img src="capturas/ej5_calculadora.jpg" width="250" alt="Ejercicio 5">

*Figura 7. Calculadora con el resultado de 7 × 8.*

1. El teclado completo tiene 4 columnas (`columnCount="4"`): dígitos del 0 al 9, C, =, +, −, × y ÷. Cada botón usa `layout_columnWeight` para repartir el ancho.
2. El botón "=" ocupa dos columnas con `layout_columnSpan="2"` y `layout_columnWeight="2"`, igual que el 0.
3. Encima del teclado hay un TextView de pantalla con `gravity="end"` y `textSize="40sp"`.
4. *Extra:* se programó una lógica básica para que la calculadora opere. En la figura 7 se ve el resultado de 7 × 8 = 56.

## 3. Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Permite construir pantallas complejas con una jerarquía plana: todas las vistas son hijas de un solo contenedor y se ubican con restricciones entre ellas. Con LinearLayout anidados, cada nivel agrega una pasada de medición, y con `layout_weight` una vista puede medirse dos veces, lo que hace más lento el dibujado. Además, ConstraintLayout ofrece guías, cadenas y porcentajes que facilitan adaptar el diseño a distintos tamaños de pantalla, como la guideline al 50 % del ejercicio 3.

**2. ¿Para qué sirve usar 0dp junto con layout_weight?**
`0dp` le indica al LinearLayout que no calcule el tamaño propio de la vista, así que todo el espacio se reparte solo según los pesos. Con `wrap_content`, primero se reserva el tamaño del contenido y después se reparte el sobrante, por lo que vistas con el mismo peso pueden terminar con anchos distintos. Además, `0dp` evita una medición extra.

**3. ¿Cuál es la diferencia entre gravity y layout_gravity?**
`gravity` alinea el **contenido dentro** de la vista, por ejemplo el texto dentro de la pantalla de la calculadora. `layout_gravity` alinea **la vista dentro de su padre**, por ejemplo la insignia en la esquina del FrameLayout. El primero lo aplica la propia vista; el segundo lo interpreta el contenedor padre.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
`dp` (*density-independent pixels*) mantiene el mismo tamaño físico en pantallas de distinta densidad: 100 px se ven grandes en una pantalla de baja densidad y pequeños en una de alta, mientras que 100 dp se ven casi iguales en ambas. `sp` funciona igual que dp, pero además respeta el tamaño de fuente que el usuario elige en los ajustes del teléfono. Eso es clave para la accesibilidad, por eso se usa solo para texto.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Cada nivel de anidamiento agrega trabajo en las fases de medición y distribución. Con pesos o RelativeLayout, algunas vistas se miden varias veces, y el costo crece con la profundidad. El resultado es una interfaz más lenta y con saltos (*jank*), sobre todo en listas. Se evita usando ConstraintLayout para aplanar la jerarquía, `<merge>` e `<include>` para no duplicar contenedores, `ViewStub` para vistas que no siempre se muestran, y revisando la jerarquía con el *Layout Inspector*.

## 4. Conclusiones

- Cada layout resuelve un tipo de problema distinto. LinearLayout sirve para apilar y repartir espacio, RelativeLayout para relaciones simples entre vistas, ConstraintLayout para pantallas complejas y adaptables, FrameLayout para superponer y GridLayout para cuadrículas.
- Los ids son la base de los layouts relativos y por restricciones. Si se pierde una referencia, se rompe la posición de todas las vistas que dependen de ella.
- Las restricciones de ConstraintLayout funcionan como fuerzas: una vista centrada necesita estar sujeta por ambos lados, y al quitar uno se desplaza hacia el otro (figura 4).
- Un diseño que se ve bien en vertical no necesariamente funciona en horizontal (figura 5). Hay que probar la rotación y prever desplazamiento.
- Compose y las vistas XML pueden convivir con `AndroidView`, lo que permite reutilizar diseños clásicos en un proyecto moderno como el visto en clase.

## 5. Recomendaciones

- Usar ConstraintLayout como opción por defecto para pantallas con varios elementos y evitar anidar más de dos o tres niveles.
- Usar siempre `dp` para medidas y `sp` para texto.
- Mover los textos a `strings.xml` para facilitar traducciones. En este taller se dejaron en el XML para seguir el código base.
- Probar cada pantalla en vertical, en horizontal y en distintos tamaños de emulador antes de entregar.
- En FrameLayout, tener en cuenta el orden de declaración y la transparencia de las imágenes al superponer elementos.
