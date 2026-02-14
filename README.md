# JUnit 5 -- Fundamentos
JUnit 5 (JUnit Jupiter)

## Anotaciones esenciales:
```java
@Test                // Marca un método como test
@DisplayName("...")  // Nombre legible para el reporte
@BeforeEach          // Se ejecuta ANTES de cada test (Setup)
@AfterEach           // Se ejecuta DESPUÉS de cada test (Cleanup)
@BeforeAll           // UNA VEZ antes de todos (debe ser static)
@AfterAll            // UNA VEZ despues de todos (debe ser static)
```

## Ciclo de vida:
```
@BeforeAll (Una sola vez)
|
|-- @BeforeEach           <-- Se repite por cada @Test
|     |-- @Test testA() 
|-- @AfterEach            <-- Se repite por cada @Test
|
|
|-- @BeforeEach           <-- Se repite por cada @Test
|     |-- @Test testB() 
|-- @AfterEach            <-- Se repite por cada @Test
|
|
|-- @BeforeEach           <-- Se repite por cada @Test
|     |-- @Test testC() 
|-- @AfterEach            <-- Se repite por cada @Test
|
@AfterAll (Una solo vez)
```

## Assertions:
```java
assertEquals(expected, actual)           // Compara valores
assertNotNull(object)                    // Verifica no null
assertTrue(condicional) m                // Verifica true
assertThrows(Exception.class, () -> {})  // Verifica exception
```

# Mockito
**El problema**: `ProductService` depende de `ProductRepository`. El repo necesita de la DB. Para un test unitario, necesitamos un `doble` del repositorio.

**Analogía**: Imaginen una película. El actor principal es el `Service`. El repositorio es un actor secundario. Para ensayar (Test), ponemos un doble de riesgo (mock) que hace lo que le decimos.

## Tres conceptos:
1. **Mock**: Objeto falso que reemplaza una dependencia real.
2. **Stub (when...thenReturn)**: Programa al mock para que retorne un valor.
3. **Verify**: Confirma que un método del mock fue invocado.

## Setup con anotaciones:
```java
@ExtendWith(MockitoExtension.class) // ACTIVA Mockito.

class ProductServiceTest {
    
    @Mock //Crea ProductRepository FALSO
    private ProductRepository productRepository;
    
    @InjectMocks // Crea ProductService REAL e inyecta el mock
    private ProductService productService;
}
```

>Mnemotécnica:
> 
> @Mock = Dependencia FALSA (el doble).
> 
> @InjectMocks = Clase REAL bajo prueba (la que recibe los dobles)

# Tests de Integración

**Que son**: Tests que verifican componentes reales juntos (repositorio + DB). Aqui SI levantamos Spring y SI tocamos base de datos.

**Analogía**: Ayer ensayamos con un doble (Mock). Hoy filmamos la escena con el actor real (la DB).

> Regla practica:
> 
> Probando repositorios? -> @DataJpaTest.
> 
> Flujo completo? -> @SpringBootTest.

## Testcontainers
**El problema**: Por defecto, `@DataJpaTest` usa `H2` (en memoria). `H2` NO es PostgreSQL. Queries que funcionan en `H2` pueden fallar en Postgres.

**La solución**: `Testcontainers` levanta un contenedor Docker con PostgreSQL REAL. EL contenedor se destruye al terminar.

> URL Magina:
> 
> `jdbc:tc:postgresql:16:///testdb`
> 
> El prefijo `tc` le dice a `Testcontainers` que levante PostgreSQL 16 automáticamente.

## JaCoCo
**Que es**: JaCoCo mide que porcentaje del código ejecutan los tests.
Genera reportes en HTML.

**Genera reporte**:
```
mvn clean test
# Abrir: target/site/jacoco/index.html
```

**Colores**:
```
> Verde = cubierto
> Rojo = Sin cubrir 
> Amarillo = Ramas parciales
```

> Meta razonable:
> 
> 80% en Servicios.
> 
> Getters/Setters no necesitan tests.
> 
> La cobertura mide cantidad, no calidad.