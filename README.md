# Examen Spring Boot Advanced - Testing
El objetivo de este examen es comprobar que se cuentan con las nociones básicas 
de testing en Spring Boot, usando JUnit.

## Contexto

Se ha creado una aplicación que crea, busca y elimina usuarios de una lista. 
La aplicación cuenta con dos entidades (usuario y domicilio), dos excepciones de negocio 
y un servicio donde se realizan las operaciones comentadas.

## Resolución
Para resolver este ejercicio se ha de completar la clase _UserServicImplTest.java_ 
situada en la ruta '_src/test/java/com/nter/evaluanter_'. Deberá contar con diversos 
tests que consigan cubrir el código de la aplicación (la clase ExamenBloque8Application.java 
no está incluida).

## Valoración

Se considerará aprobado el examen siempre y cuando se cumplas los siguientes puntos: 

- **Cobertura**: será necesaria una cobertura mínima del 80% del código.
- **Buenas prácticas**: el examen pasará un análisis de calidad de Sonarqube. 
No deberá contar con más de 7 issues en la clase _UserServicImplTest.java_.
- **Etiquetas**: será necesario usar al menos dos etiquetas de JUnit.

## Entrega

Se subirá el archivo _UserServicImplTest.java_ a la tarea de Classroom en el tiempo establecido.

### Recomendaciones

- El código usa la librería Lombok, por lo que es importante que habilites el uso del procesador
 de anotaciones de tu IDE.
- Se recomienda el uso de @Builder ya que facilita las pruebas en los tests.
- Es importante testear todas las clases y escenarios dentro del código.
