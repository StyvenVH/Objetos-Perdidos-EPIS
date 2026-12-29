# Objetos perdidos de la EPIS

Universidad Nacional de Huancavelica · Ingeniería de Sistemas  
Técnicas de Programación y Estructura de Datos · II ciclo, sección B

Aplicación de consola en Java 21 para registrar objetos encontrados en la universidad y consultar cuáles siguen pendientes de devolución.

## Uso

| Opción | Acción |
|---|---|
| 1. Registrar | Añade una descripción y rechaza textos vacíos o repetidos. |
| 2. Buscar | Comprueba si la descripción completa está en la lista. |
| 3. Mostrar | Muestra todos los objetos pendientes. |
| 4. Entregar | Retira de la lista el objeto devuelto. |
| 5. Salir | Cierra el programa. |

Por ejemplo, registra «cartuchera», búscala y entrégala. Al volver a mostrar la lista, la cartuchera ya no aparece.

## Estructura de datos y almacenamiento

El programa usa un ArrayList de textos. La búsqueda lineal con contains compara descripciones completas. El programa convierte la entrada a minúsculas y quita espacios en los extremos. Si hay objetos parecidos, conviene distinguirlos por color o lugar de hallazgo.

Los cambios se guardan en objetos.txt, un fichero local que se recupera al iniciar el programa. Solo se conservan los objetos pendientes.

## Ejecución en Eclipse

1. Descarga y extrae el proyecto. En Eclipse elige File → Import → General → Existing Projects into Workspace y selecciona la carpeta extraída.
2. Abre [ObjetosPerdidos.java](src/EPF/ObjetosPerdidos.java) y selecciona Run As → Java Application.
3. Para ejecutar la prueba, abre [ObjetosPerdidosTest.java](test/EPF/ObjetosPerdidosTest.java) y selecciona Run As → JUnit Test.

La prueba de JUnit 5 incluye cinco comprobaciones sobre el registro y la entrega. Consulta el [resultado de ejecución](pruebas.txt). Para navegar por la documentación Javadoc, abre doc/index.html en el navegador después de descargar el proyecto.
