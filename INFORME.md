# Informe del Taller práctico: Layouts en Android Studio

**Estudiante:** David León  
**Carrera:** Ingeniería en Ciencias Computacionales, UTPL  
**Proyecto base:** Taller2_Bim2 (el proyecto que hicimos en clase con Jetpack Compose)  
**Repositorio:** https://github.com/dlleon2/taller-pr-ctico-layouts-en-android-studio_david-leon  
**Pruebas:** Android Studio Rabbit 3 con el emulador Medium Phone API 37

## 1. Cómo está organizado el proyecto

Usé el proyecto de clase como base. En la pantalla principal (HOME.kt) puse un botón para cada ejercicio. Para cambiar de pantalla usé lo mismo que vimos en clase: una variable de estado en MainActivity.

Cuando se presiona un botón se abre EJERCICIO.kt, que muestra el layout XML del ejercicio. Para poder mostrar un XML dentro de Compose usé AndroidView. Cada pantalla tiene un botón Regresar y también funciona el botón atrás del celular.

| Botón | Layout | Archivo |
|---|---|---|
| Ejercicio 1 | LinearLayout, tarjeta de perfil | ejercicio1.xml |
| Ejercicio 2 | RelativeLayout, tarjeta de noticia | ejercicio2.xml |
| Ejercicio 3 | ConstraintLayout, pantalla de login | ejercicio3.xml |
| Ejercicio 4 | FrameLayout, insignia y banner | ejercicio4.xml |
| Ejercicio 5 | GridLayout, calculadora | ejercicio5.xml |

<img src="capturas/00_botonera.jpg" width="250" alt="Botonera principal">

Figura 1. Pantalla principal con los botones de cada ejercicio.

## 2. Desarrollo de los ejercicios

### Ejercicio 1: LinearLayout (tarjeta de perfil)

<img src="capturas/ej1_linearlayout.jpg" width="250" alt="Ejercicio 1"> <img src="capturas/ej1_weight2.jpg" width="250" alt="Ejercicio 1 con weight 2">

Figura 2. A la izquierda la versión final. A la derecha la prueba con layout_weight en 2.

1. Los botones tienen ancho 0dp y layout_weight en 1, por eso todos ocupan el mismo ancho.
2. Cuando cambié el layout_weight de Mensaje a 2, ese botón se hizo el doble de ancho que los otros. Esto pasa porque el peso no es un tamaño fijo, sino la parte del espacio que le toca a cada botón. Con pesos 1, 2 y 1 el espacio se divide en 4 partes y Mensaje se queda con 2, o sea la mitad. En la captura se ve que Compartir quedó tan angosto que su texto se partió en dos líneas.
3. Agregué el botón Compartir con layout_weight en 1, así los tres botones quedan del mismo tamaño.
4. Agregué una biografía con maxLines en 3. Puse un texto largo a propósito y se corta en la tercera línea con puntos suspensivos.

### Ejercicio 2: RelativeLayout (tarjeta de noticia)

<img src="capturas/ej2_relativelayout.jpg" width="250" alt="Ejercicio 2">

Figura 3. Tarjeta de noticia con el autor y el botón Leer más.

1. Agregué el TextView del autor debajo de la fecha usando layout_below.
2. El botón Leer más antes estaba debajo de la imagen. Lo cambié con layout_alignBottom para que su borde de abajo quede igual que el de la imagen, y sigue pegado a la derecha.
3. Si se borra el id de la imagen, las demás vistas ya no saben dónde ubicarse, porque en RelativeLayout cada vista se coloca en relación con otra usando su id. El título, la fecha, el autor y el botón dependen de la imagen. Si el id no existe el proyecto ni siquiera compila. Y si también se quitan esas reglas, todas las vistas se van a la esquina de arriba a la izquierda, una encima de otra.

### Ejercicio 3: ConstraintLayout (pantalla de login)

<img src="capturas/ej3_constraintlayout.jpg" width="250" alt="Ejercicio 3"> <img src="capturas/ej3_sin_restriccion_start.jpg" width="250" alt="Ejercicio 3 sin restricción">

Figura 4. A la izquierda el login terminado. A la derecha el enlace de registro sin su restricción del lado izquierdo.

<img src="capturas/ej3_horizontal.jpg" width="520" alt="Ejercicio 3 en horizontal">

Figura 5. El login con el emulador en horizontal.

1. Al girar el emulador la pantalla queda muy baja. Con el diseño original, que tenía 64dp de margen arriba, el botón y el enlace se salían de la pantalla. Lo arreglé bajando el margen a 24dp y poniendo todo dentro de un ScrollView para poder bajar.
2. Agregué el CheckBox Recordarme entre la contraseña y los botones. Para eso cambié la restricción de arriba de los botones para que apunte al CheckBox.
3. Agregué una guideline vertical al 50%. El botón Ingresar va desde el borde izquierdo hasta la guía y Cancelar desde la guía hasta el borde derecho. Así cada uno ocupa la mitad.
4. Quité la restricción constraintStart del enlace "¿No tienes cuenta? Regístrate". Antes el enlace estaba centrado porque tenía restricciones de los dos lados. Al quitar una, solo queda la del lado derecho y el texto se pega a la derecha, como se ve en la figura 4. Si se quitan las dos, la vista se va al borde izquierdo y Android Studio muestra una advertencia.

### Ejercicio 4: FrameLayout (insignia de notificación)

<img src="capturas/ej4_framelayout.jpg" width="250" alt="Ejercicio 4"> <img src="capturas/ej4_orden_invertido.jpg" width="250" alt="Ejercicio 4 con orden invertido">

Figura 6. A la izquierda la versión final. A la derecha con el orden de las vistas cambiado.

1. Moví la insignia a la esquina de abajo a la derecha cambiando layout_gravity a bottom|end.
2. En un FrameLayout las vistas se dibujan en el orden en que están en el XML, y la última queda encima. Cuando puse el TextView antes que la imagen, la imagen quedó adelante y tapó una parte de la insignia. No la tapó toda porque el ícono es redondo y sus esquinas son transparentes. Con una imagen cuadrada la insignia ya no se vería.
3. Hice un segundo ejemplo tipo banner: una imagen de fondo que ocupa todo el espacio y un texto centrado encima.

### Ejercicio 5: GridLayout (calculadora)

<img src="capturas/ej5_calculadora.jpg" width="250" alt="Ejercicio 5">

Figura 7. Calculadora mostrando el resultado de 7 por 8.

1. Completé el teclado de 4 columnas con los números del 0 al 9, C, igual, más, menos, por y dividido. Todos los botones usan layout_columnWeight para repartirse el ancho.
2. El botón igual ocupa dos columnas con layout_columnSpan en 2, igual que el 0.
3. Arriba del teclado puse un TextView como pantalla, alineado a la derecha y con tamaño de 40sp.
4. Además le programé las operaciones básicas para que funcione. En la figura 7 se ve que 7 por 8 da 56.

## 3. Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Con ConstraintLayout todas las vistas están en un solo contenedor y se ubican con restricciones. Si se anidan muchos LinearLayout, el celular tiene que medir cada nivel por separado y la pantalla se vuelve más lenta. También es más fácil adaptarse a distintas pantallas, por ejemplo con la guideline al 50% que usé en el ejercicio 3.

**2. ¿Para qué sirve usar 0dp junto con layout_weight?**
Con 0dp el espacio se reparte solo según los pesos. Si se usa wrap_content, primero se le da a cada vista el tamaño de su contenido y después se reparte lo que sobra, entonces dos vistas con el mismo peso pueden quedar de diferente ancho. Además con 0dp el celular hace menos cálculos.

**3. ¿Cuál es la diferencia entre gravity y layout_gravity?**
gravity alinea lo que está dentro de la vista, como el texto de la pantalla de la calculadora. layout_gravity alinea la vista dentro del contenedor que la tiene, como la insignia en la esquina del FrameLayout.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
Los dp hacen que las cosas se vean del mismo tamaño en celulares con distinta densidad de pantalla. Si se usaran píxeles, un botón se vería grande en un celular y pequeño en otro. Los sp funcionan igual, pero además respetan el tamaño de letra que el usuario elige en la configuración del celular. Eso ayuda a las personas que necesitan letras más grandes.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Mientras más layouts hay uno dentro de otro, más trabajo tiene el celular para medir y dibujar la pantalla. Esto hace que la app se ponga lenta o se trabe, sobre todo en listas. Se puede evitar usando ConstraintLayout para tener menos niveles, usando include y merge para reutilizar partes sin agregar contenedores, y revisando la pantalla con el Layout Inspector de Android Studio.

## 4. Conclusiones

- Cada layout sirve para algo distinto. LinearLayout sirve para poner elementos en fila o columna, RelativeLayout para ubicar vistas en relación con otras, ConstraintLayout para pantallas más complejas, FrameLayout para poner cosas encima de otras y GridLayout para cuadrículas.
- Los id son muy importantes en RelativeLayout y ConstraintLayout. Si se pierde uno, las vistas que dependen de él se desordenan.
- En ConstraintLayout una vista queda centrada cuando tiene restricciones de los dos lados. Si se quita una, se va hacia el otro lado.
- Una pantalla que se ve bien en vertical puede verse mal en horizontal, por eso hay que probar girando el emulador.
- Se pueden usar layouts XML dentro de un proyecto hecho en Compose con AndroidView.

## 5. Recomendaciones

- Usar ConstraintLayout cuando la pantalla tenga varios elementos y no meter muchos layouts uno dentro de otro.
- Usar siempre dp para medidas y sp para textos.
- Guardar los textos en strings.xml. En este taller los dejé en el XML para seguir el código base del profesor.
- Probar cada pantalla en vertical y en horizontal antes de entregar.
- En FrameLayout tener cuidado con el orden de las vistas en el XML.
