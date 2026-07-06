# Evaluacion Set y Map

## Método A: filtarYOrdenarTickets

### Implementación utilizada: 
Utilize un Set<> para almacenar los tickets y un TreeSet<>, por que es mas facil, el ordena de manera alfabética los tickets y elimina duplicados.

### Porque se escogio esa implementación?:
Por que el treeSet es mas sencillo y mas rapido, me ahorra de realizar un gran código, me valida los repetidos y me los ordena y solo tuve que añadir unas reglas de guardado.

### Cómo se garantiza la unicidad de los datos:
Es gracias al comparador personalizado, este me valida los datos dandole ciertos limites, y cuando dos tickets se parecen, me retorna 0, es decir solo me guarda uno de los tickets.

### Cómo se conserva o define el orden de los resultados:
Gracias al TreeSet me ordena de manera alfabética y al comparador personalizado.

### Ecplicación de la lógica implementada: 
Primero se recorre una lista de tickets, se compara la prioridad para que se ordene de manera descendente utilizando un comparador personalizado, si dos tickets se parecen, se ordena por nombre de técnico de forma ascendente y si la prioridad y el nombre se parecen, el comoarador solo guarda uno de los dos, al final retorna una lista ordena y filtrada.

## Método B: AgruparCodigosPorEdad

### Implementacion utilizada:
 Utilize el Map<String, Set<String>> ya que me permite guadar ciertos parametros para las llaves y el TreeMap<>, me ordena estos parametros de manera alfabética y eliminando los repetidos.

### Porque se escogio esa implementación?:
El treeMap<>, por lo dicho, es mas eficiente, y el Map, fue el que me permitio guardar los parametros que hiba a utilizar.

### Cómo se garantiza la unicidad de los datos:
Por el .split("-")[1], me permitio solo conservar los numeros, y si gracias a las Keys, no se repetian los mismos numeros en cada parametro ALTA, MEDIA, BAJA.

### Cómo se conserva o define el orden de los resultados:
Esto es gracias a los LinkedHashSet que me elimina repetidos, y me ordena los datos en manera que fueron insertados.

### Explicaciónde la lógica implementada: 
Se crea un TreeMap para almacenar parametros y 3 LinkedHashSet que me permiten ordenar los tickets de manera en la que llegan y eliminando repetidos, despues se recorre una lista de tickets, y se los va comparando con la prioridad minima, al final se devuelve una lista con las llaves y su codigo con su prioridad ya filtradas