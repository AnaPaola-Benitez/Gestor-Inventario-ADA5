# Gestor Inventario - ADA5

Actividad en el que se realizaron pruebas unitarias, se corrigieron errores, una refactorización y se hizo una documentación usando Javadoc. 

## Correcciones hechas: 

- Se añadió una validación para que los descuentos estén en el rango de 0 a 100.
- Se corrigió que cuando la cantidad de productos disponibles sea igual a lo pedido, el pedido pueda proceder y se considere que sí hay suficiente stock.
- Se añadió una validación para que no haya números de lote negativos o iguales a 0.

- También se aplicó la refactorizacion Replace Magic Number with Symbolic Constant en el valor 0.05 y 100 y se reemplazaron por constantes para evitar números mágicos y entender mejor el código.


## Pruebas unitarias:

Se hicieron 4 pruebas unitarias con JUnit 5 siguiendo la estructura AAA (Arrange, Act, Assert).

- Cálculo del precio con descuento
- validar descuento negativo
- verificar stock exacto
- validar numero de lote negativo
