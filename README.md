# HelloFormCompose

Aplicación sencilla desarrollada con **Jetpack Compose** que permite introducir un nombre, pulsar un botón y mostrar un saludo personalizado.  
Es tu primer formulario Compose sin usar XML: todo está hecho en **código declarativo Kotlin**.

---

## Funcionalidad

1. Escribe tu nombre en el campo de texto.  
2. Pulsa el botón **"Saludar"**.  
3. La aplicación mostrará:
   - Si el campo está vacío → “Introduce tu nombre”.
   - Si tiene texto → “ Hola, <nombre>”.

---

## Tecnologías y componentes

- **Jetpack Compose (Material 3)**
- **Kotlin**
- **Estado con `rememberSaveable`**
- **Composable functions** (`TextField`, `Button`, `Text`, `Column`, etc.)

---

## Características destacadas

| Característica | Descripción |
|----------------|-------------|
| Estado reactivo | La UI se actualiza automáticamente al cambiar el estado (`rememberSaveable`). |
| Validación | Si el campo está vacío, muestra un mensaje pidiendo el nombre. |
| Botón deshabilitado | El botón se desactiva cuando no hay texto (`enabled = name.isNotBlank()`). |
| Ocultar teclado | Se oculta el teclado automáticamente al pulsar “Saludar”. |
| Contador de caracteres | Límite de 20 caracteres y contador visible (`supportingText`). |
