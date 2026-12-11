# Informe — Taller práctico: Layouts en Android Studio

**Estudiante:** David León · Ingeniería en Ciencias Computacionales · UTPL
**Proyecto base:** `Taller2_Bim2`, el proyecto desarrollado en clase (Jetpack Compose)

## Estructura

La botonera principal (`HOME.kt`) tiene un botón por ejercicio. Para navegar se usa el mismo patrón visto en clase: una variable de estado en `MainActivity`. Al presionar un botón se abre `EJERCICIO.kt`, que muestra el layout XML del ejercicio con `AndroidView`, la forma de usar vistas clásicas dentro de Compose. La ventana tiene un botón **Regresar** y también responde al botón atrás del sistema.

| Botón | Layout | Archivo |
|---|---|---|
| Ejercicio 1 | LinearLayout — tarjeta de perfil | `res/layout/ejercicio1.xml` |
| Ejercicio 2 | RelativeLayout — tarjeta de noticia | `res/layout/ejercicio2.xml` |
| Ejercicio 3 | ConstraintLayout — login | `res/layout/ejercicio3.xml` |
| Ejercicio 4 | FrameLayout — insignia y banner | `res/layout/ejercicio4.xml` |
| Ejercicio 5 | GridLayout — calculadora | `res/layout/ejercicio5.xml` |

## Desarrollo de las tareas

### Ejercicio 1 · LinearLayout
1. Con `layout_width="0dp"` y `layout_weight="1"`, los botones Seguir y Mensaje ocupan el mismo ancho.
2. **Con `layout_weight="2"` en Mensaje**, ese botón pasa a ocupar el doble que Seguir: 2/3 del espacio frente a 1/3. El peso no es un tamaño fijo. Es la proporción en que el LinearLayout reparte el espacio sobrante entre las vistas, así que con pesos 1 y 2 el espacio se divide en tres partes.
3. Se agregó el botón **Compartir** con `layout_weight="1"`. Los tres botones quedan iguales, cada uno con 1/3 del ancho.
4. La biografía usa `android:maxLines="3"` y `android:ellipsize="end"`. Si el texto es más largo, se corta en la tercera línea con "…".

### Ejercicio 2 · RelativeLayout
1. Se agregó `tvAutor` con `layout_below="@id/tvFecha"` y `layout_toEndOf="@id/imgNoticia"`.
2. El botón "Leer más" cambió de `layout_below="@id/imgNoticia"` a `layout_alignBottom="@id/imgNoticia"`. Ahora su borde inferior coincide con el de la imagen y sigue alineado a la derecha con `layout_alignParentEnd`.
3. **Si se elimina el id de la imagen:** en RelativeLayout cada vista se ubica en relación con otra a través de su id. El título, la fecha, el autor y el botón dependen de `@id/imgNoticia`. Si ese id desaparece, las referencias no se pueden resolver y el proyecto no compila. Si además se quitan esas reglas, las vistas pierden su referencia y RelativeLayout las coloca por defecto en la esquina superior izquierda, todas encimadas sobre la imagen.

### Ejercicio 3 · ConstraintLayout
1. **Rotación:** en horizontal, el diseño original no entra completo. El título tiene 64 dp de margen superior y la altura útil es pequeña, así que el botón y el enlace quedan fuera de la pantalla. El margen se redujo a 24 dp y el diseño se envolvió en un `ScrollView`, para poder llegar siempre a todos los campos.
2. Se agregó el CheckBox **Recordarme** debajo de la contraseña. El botón cambió `constraintTop_toBottomOf` de `etClave` a `cbRecordarme`.
3. Se agregó una `Guideline` vertical con `layout_constraintGuide_percent="0.5"`. **Ingresar** va desde el borde izquierdo hasta la guía y **Cancelar** desde la guía hasta el borde derecho. Ambos usan ancho `0dp` (*match constraint*), así que cada uno ocupa la mitad.
4. **Eliminar una restricción horizontal:** al quitar `constraintStart_toStartOf="parent"` de "¿No tienes cuenta? Regístrate", la vista ya no está "jalada" desde los dos lados y deja de centrarse. Queda pegada al lado que sí conserva su restricción, en este caso la derecha. Si se quitan ambas restricciones horizontales, la vista no tiene posición en X y se va a x = 0, el borde izquierdo. Android Studio también lo marca como advertencia (*missing constraints*).

### Ejercicio 4 · FrameLayout
1. La insignia pasó de `layout_gravity="top|end"` a `"bottom|end"`, es decir, a la esquina inferior derecha.
2. **Orden de las vistas:** FrameLayout dibuja sus hijos en el orden del XML, cada uno encima del anterior. La última vista declarada queda al frente. Si el TextView de la insignia se escribe antes que el ImageView, la imagen se dibuja después y lo tapa.
3. Segundo ejemplo: un banner con imagen de fondo (`match_parent`, `scaleType="centerCrop"`) y un texto centrado encima con `layout_gravity="center"`.

### Ejercicio 5 · GridLayout
1. Teclado completo de 4 columnas (`columnCount="4"`): dígitos del 0 al 9, C, =, +, −, × y ÷. Cada botón usa `layout_columnWeight` para repartir el ancho.
2. El botón "=" ocupa dos columnas con `layout_columnSpan="2"` y `layout_columnWeight="2"`, igual que el 0.
3. Encima del teclado hay un TextView de pantalla con `gravity="end"` y `textSize="40sp"`.
4. *Extra:* se programó una lógica básica para que la calculadora haga operaciones.

## Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Permite construir pantallas complejas con una jerarquía plana: todas las vistas son hijas de un solo contenedor y se ubican con restricciones entre ellas. Con LinearLayout anidados, cada nivel agrega una pasada de medición, y con `layout_weight` una vista puede medirse dos veces. Esto vuelve más lento el dibujado. Además, ConstraintLayout ofrece guías, cadenas y porcentajes que facilitan adaptar el diseño a distintos tamaños de pantalla.

**2. ¿Para qué sirve usar 0dp junto con layout_weight?**
`0dp` le indica al LinearLayout que no calcule el tamaño propio de la vista. Así, todo el espacio se reparte solo según los pesos. Si se usa `wrap_content`, primero se reserva el tamaño del contenido y después se reparte el sobrante, por lo que vistas con el mismo peso pueden terminar de anchos distintos. Además, `0dp` evita una medición extra y es más eficiente.

**3. ¿Cuál es la diferencia entre gravity y layout_gravity?**
`gravity` alinea el **contenido dentro** de la vista, por ejemplo el texto dentro de un TextView o los hijos dentro de un LinearLayout. `layout_gravity` alinea **la vista dentro de su padre**, por ejemplo la insignia en la esquina del FrameLayout. El primero lo aplica la propia vista; el segundo lo interpreta el contenedor padre.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
`dp` (*density-independent pixels*) mantiene el mismo tamaño físico en pantallas de distinta densidad. 100 px se ven grandes en una pantalla de baja densidad y pequeños en una de alta, mientras que 100 dp se ven casi iguales en ambas. `sp` funciona como dp, pero además respeta el tamaño de fuente que el usuario elige en los ajustes del teléfono. Eso es importante para la accesibilidad, por eso se usa solo para texto.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Cada nivel de anidamiento agrega trabajo en las fases de medición y distribución. Con pesos o RelativeLayout, algunas vistas se miden varias veces, y el costo crece con la profundidad. El resultado es una interfaz más lenta y con saltos (*jank*), sobre todo en listas. Se evita usando ConstraintLayout para aplanar la jerarquía, `<merge>` e `<include>` para no duplicar contenedores, `ViewStub` para vistas que no siempre se muestran, y revisando la jerarquía con el *Layout Inspector*.

## Conclusiones

- Cada layout resuelve un tipo de problema distinto. LinearLayout sirve para apilar y repartir espacio, RelativeLayout para relaciones simples entre vistas, ConstraintLayout para pantallas complejas y adaptables, FrameLayout para superponer y GridLayout para cuadrículas.
- Los ids son la base de los layouts relativos y por restricciones. Si se pierde una referencia, se rompe la posición de todas las vistas que dependen de ella.
- Un diseño que se ve bien en vertical no necesariamente funciona en horizontal. Hay que probar la rotación y prever desplazamiento.
- Compose y las vistas XML pueden convivir con `AndroidView`, lo que permite reutilizar diseños clásicos en un proyecto moderno.

## Recomendaciones

- Usar ConstraintLayout como opción por defecto para pantallas con varios elementos y evitar anidar más de dos o tres niveles.
- Usar siempre `dp` para medidas y `sp` para texto.
- Mover los textos a `strings.xml` para facilitar traducciones. En este taller se dejaron en el XML para seguir el código base.
- Probar cada pantalla en vertical, en horizontal y en distintos tamaños de emulador antes de entregar.
