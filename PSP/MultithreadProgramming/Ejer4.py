# EJERCICIO 4 - Factorial de 20 repartido en rangos con ThreadPoolExecutor
# BUSCA EN LA TEORÍA:
#   ThreadPoolExecutor, qué es y ventajas -> pág. 35-36
#   submit() y Future / result()          -> pág. 35 y 38 (sección 7.2)
#   map() (alternativa)                   -> pág. 37 (sección 7.1)
#   "Hidden synchronisation"              -> pág. 36 (no hace falta Lock: cada tarea devuelve su resultado)
import concurrent.futures

def producto_rango(inicio, fin):
    # Producto parcial de inicio a fin, ambos incluidos.
    # La tarea RETURN el resultado; el pool lo guarda en un Future (pág. 35)
    resultado = 1
    for i in range(inicio, fin + 1):
        resultado *= i
    return resultado

if __name__ == "__main__":
    n = 20
    # Dividimos 1..20 en 4 rangos: cada hilo calculará uno
    rangos = [(1, 5), (6, 10), (11, 15), (16, 20)]

    # max_workers = nº máximo de hilos del pool (pág. 36).
    # El "with" espera a que terminen todas las tareas al salir del bloque
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        # submit(): envía UNA tarea al pool y devuelve un Future (pág. 38)
        futuros = [executor.submit(producto_rango, ini, fin) for ini, fin in rangos]
        # result(): bloquea hasta que la tarea acaba y devuelve su return (pág. 38)
        parciales = [f.result() for f in futuros]

    print(f"Productos parciales: {parciales}")

    # El hilo principal combina los resultados multiplicándolos
    factorial = 1
    for p in parciales:
        factorial *= p

    print(f"Factorial de {n}: {factorial}")  # 2432902008176640000