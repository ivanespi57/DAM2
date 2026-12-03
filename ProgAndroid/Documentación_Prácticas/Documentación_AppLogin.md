# Práctica 1: Ampliación de la App de Login

Iván Espí Asins - DAM 2

## ¿Qué es lo que más me ha costado?

Lo que más me ha costado ha sido controlar la validación de los campos.
No quería que todos los campos se comportasen igual: el nombre y los
apellidos solo pueden contener letras y espacios, el correo tiene que
tener un formato válido y el teléfono debe tener nueve dígitos y empezar
por 6, 7, 8 o 9.

Para hacer estas comprobaciones he utilizado expresiones regulares
(`Regex`). Al principio puede resultar un poco difícil entender cómo se
escribe cada patrón, sobre todo el del correo y el del teléfono. También
he tenido que controlar que el teléfono no sea obligatorio, pero que dé
error si se introduce y no cumple el formato.

Otra parte que me ha costado ha sido controlar cuándo se muestran los
errores. He utilizado la variable `mostrarErrores` para que los mensajes
no aparezcan nada más abrir la pantalla, sino cuando el usuario intenta
guardar o salir sin haber rellenado correctamente los datos.

## La navegación y el botón de volver

También he tenido que trabajar con la navegación entre las dos
pantallas. He utilizado `NavController` para pasar de `PantallaHome` a
`PantallaPerfil` y para volver al inicio con `popBackStack()`.

La parte más delicada ha sido impedir que se pueda salir del perfil
cuando hay campos obligatorios sin rellenar o datos incorrectos. Para
ello he utilizado `BackHandler`, que permite controlar la acción de
volver del dispositivo. Además, he hecho que el botón **Volver** de la
barra superior utilice la misma comprobación.

De esta forma, si los datos no son correctos, aparece un mensaje y el
usuario permanece en la pantalla para corregirlos.

## El funcionamiento del botón Guardar

Otra parte que he tenido que controlar es el funcionamiento del botón
**Guardar**. Quería que no mostrase el mensaje de que los datos se han
guardado si todavía hay algún campo incorrecto.

Para ello he utilizado la variable `todoCorrecto`, que comprueba si
todos los campos cumplen las condiciones. Si todo está bien, aparece el
mensaje "Información guardada correctamente". En cambio, si hay algún
error, se muestran los campos que hay que corregir.

Me ha costado un poco organizar todas las comprobaciones para que el
botón y el botón de volver funcionen correctamente.

## Los mensajes de aviso

También he tenido que aprender a mostrar mensajes en pantalla utilizando
`Snackbar`. Quería que el usuario recibiese información cuando guardase
los datos o cuando intentase salir sin haber rellenado correctamente
los campos.

Para conseguirlo he utilizado `SnackbarHostState` y
`rememberCoroutineScope()`. Esta parte me ha resultado algo más
complicada porque he tenido que utilizar una corrutina para mostrar los
mensajes.

## Mantener los datos de los campos

Para guardar temporalmente lo que el usuario escribe en cada campo he
utilizado `rememberSaveable` junto con `mutableStateOf`.

Al principio puede resultar un poco confuso entender cómo funcionan
estas variables, pero sirven para que Compose sepa cuándo cambia un
valor y actualice la pantalla cuando sea necesario.

También he utilizado estas variables para controlar si se deben mostrar
los errores o no.
