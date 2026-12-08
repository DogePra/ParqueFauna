# Pruebas del programa

Ejecuté el programa con `java -cp out app.Main` y fui escribiendo los datos por teclado. Los casos del 1 al 14 se probaron en una misma ejecución. Los casos 15 y 16 se probaron en otra ejecución, sin animales registrados. Estas son las salidas que obtuve.

| # | Caso | Datos usados | Resultado esperado | Resultado obtenido | Estado |
|---|------|--------------|--------------------|--------------------|--------|
| 1 | Registrar animal válido | Pato con ID 1, edad 2, peso 1.5, energía 100, hábitat Laguna | El animal se registra | "Animal registrado con el ID 1." | Correcto |
| 2 | ID existente | Otro pato con ID 1 | Rechazar el registro | "Ya existe un animal con el ID 1." | Correcto |
| 3 | Edad negativa | Perro con edad -1 | Mostrar error y no registrar | "Error: La edad no puede ser negativa." | Correcto |
| 4 | Peso negativo | Perro con peso -2 | Mostrar error y no registrar | "Error: El peso debe ser mayor que cero." | Correcto |
| 5 | Buscar animal inexistente | ID 999 | Avisar que no existe | "No existe un animal con ese ID." | Correcto |
| 6 | Pato vuela con energía 100 | Pato ID 1, actividad volar | Queda con energía 85 | "Pato1 esta volando." y "Energia restante: 85" | Correcto |
| 7 | Elefante intenta volar | Elefante ID 2, actividad volar | Capacidad no soportada | "Capacidad no soportada." | Correcto |
| 8 | Delfín nada con energía 5 | Delfín ID 5, actividad nadar | Energía insuficiente | "Delfin1 no tiene energia suficiente para nadar." | Correcto |
| 9 | Alimentar sin parámetros | Perro ID 6 con energía 90 | Queda con energía 100 | "Perro2 comio." y "Energia actual: 100" | Correcto |
| 10 | Descansar 30 minutos | Koala ID 7 con energía 80 | Queda con energía 100 | "Koala1 descanso 30 minutos." y "Energia actual: 100" | Correcto |
| 11 | Duplicar animal | Duplicar Pato ID 1 | Copia registrada con ID nuevo | "Animal registrado con el ID 3." y "Se duplico el animal. Nuevo ID: 3" | Correcto |
| 12 | Modificar copia | Cambiar nombre de la copia ID 3 a PatoCopia | La copia cambia y el original no | Al buscar ID 3 aparece "PatoCopia"; al buscar ID 1 sigue "Pato1" con energía 85 | Correcto |
| 13 | Eliminar animal | Eliminar ID 3 | Sale de todas las colecciones | "Animal eliminado."; en la lista ya no aparece el ID 3 y en voladores solo queda Pato1 | Correcto |
| 14 | Clasificar varias capacidades | Opción 14 | Mostrar animales con dos o más capacidades | Pato1 con 3; Elefante1, Delfin1, Perro2 y Koala1 con 2 | Correcto |
| 15 | Estadísticas sin animales | Opción 15 en un parque vacío | Mostrar cero y no dar error | "Total de animales: 0", capacidades en 0 y "No hay animales para calcular promedios." | Correcto |
| 16 | Opción inválida | Escribir "abc" y luego 99 | Avisar y volver al menú | "Opcion invalida." en los dos casos y el menú continúa | Correcto |

También ejecuté las estadísticas con los 5 animales de la prueba: mostraron total 5, promedio de edad 5.20, promedio de peso 634.90, promedio de energía 78.00, el elefante como animal de mayor peso y de mayor edad, un animal con energía menor a 20 y 1 alimentación en total.
