# ParqueFauna

**Integrantes:**
- Mateo Andramunio
- Alejandro Freire

ParqueFauna es un proyecto de Programación Orientada a Objetos hecho en Java. Simula un parque con animales de distintos tipos: se pueden registrar, buscar, modificar, eliminar, alimentar, poner a descansar, duplicar y hacer que realicen actividades como volar, nadar, caminar, trepar, correr o bucear. También muestra estadísticas del parque.

El proyecto tiene 27 clases concretas de animales, 5 clases abstractas intermedias (Mamifero, Ave, Reptil, Pez e Invertebrado), la clase abstracta Animal, 6 interfaces de capacidades y la clase de servicio ParqueFauna.

## Estructura del proyecto

```
ParqueFauna/
  README.md
  diagramas/
    UML.png
    UML.puml
  documentacion/
    matriz_capacidades.csv
    pruebas.md
  src/
    app/
      Main.java
    contratos/
      Volador.java, Nadador.java, Caminante.java, Trepador.java, Corredor.java, Buceador.java
    modelo/
      Animal.java, clases abstractas y clases concretas
    servicios/
      ParqueFauna.java
```

## Cómo compilar

Desde la carpeta ParqueFauna, en una consola:

```
javac --release 17 -encoding UTF-8 -d out -sourcepath src src/app/Main.java
```

Si tu versión de Java no reconoce `--release 17`, usa:

```
javac -encoding UTF-8 -d out -sourcepath src src/app/Main.java
```

## Cómo ejecutar

```
java -cp out app.Main
```

Al registrar un animal se puede escribir el ID que uno quiera o poner `0` para que el programa asigne uno nuevo. La energía siempre se maneja entre 0 y 100.

## Documentación

- Las capacidades de cada animal están en `documentacion/matriz_capacidades.csv`.
- Los casos de prueba ejecutados están en `documentacion/pruebas.md`.
- El diagrama de clases está en `diagramas/UML.png` y su código fuente en `diagramas/UML.puml`.

## Preguntas

**1. ¿Qué ventajas proporciona la herencia multinivel?**

Permite reutilizar el código. Animal guarda lo común, Mamifero agrega el tipo de pelaje y cada animal concreto agrega lo suyo. Así no se repiten atributos ni métodos en todas las clases y el código queda más ordenado.

**2. ¿Por qué las capacidades son interfaces?**

Porque un animal puede tener varias capacidades a la vez y en Java solo se puede heredar de una clase. Las interfaces permiten implementar volar, nadar, caminar, etc. sin obligar a todos los animales a tener los mismos métodos.

**3. ¿Qué diferencia existe entre extends e implements?**

`extends` se usa para heredar de una clase y solo se puede una vez. `implements` se usa para cumplir con una interfaz y se pueden implementar varias. Con `extends` se comparte código y con `implements` se está obligado a escribir los métodos.

**4. ¿Por qué un animal puede pertenecer a varias colecciones?**

Porque las colecciones están separadas por capacidad. Si un pato vuela, nada y camina, se guarda en las tres listas. No se crean objetos distintos: es el mismo animal agregado en cada lista que cumple.

**5. ¿Qué ventaja proporciona el retorno covariante?**

Al sobrescribir `copia()` cada animal devuelve su propio tipo, por ejemplo `Pato`. Así no hay que hacer casting al recibir la copia. El código es más claro y se evitan errores de tipo.

**6. ¿Por qué usar instanceof antes de un casting?**

Porque primero se comprueba que el objeto realmente tenga esa capacidad o tipo. Si se hace el casting sin revisar, el programa puede lanzar una excepción. Con `instanceof` se muestra "capacidad no soportada" y el programa sigue funcionando.

**7. ¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?**

El HashMap busca por la clave y no tiene que recorrer toda la lista. Para buscar un animal por ID es más rápido y directo. El ArrayList se sigue usando para recorrer todos los animales y para las listas por capacidad.

**8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?**

Se crea una clase nueva que herede de Mamifero, Ave, Reptil, Pez o Invertebrado y que implemente sus interfaces. El servicio la clasifica solo con `instanceof`. Las clases del modelo y el servicio no se tocan; solo se agrega una opción en el menú de registro.
