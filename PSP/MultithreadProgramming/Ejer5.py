# EJERCICIO 5 - Sumar 1..1.000.000 dividiendo la lista en 4 partes (ThreadPoolExecutor)
# BUSCA EN LA TEORÍA:
#   ThreadPoolExecutor -> pág. 35-36
#   submit() + result() -> pág. 38 (sección 7.2)
# (Mismo patrón que el ejercicio 4: cada tarea devuelve su parcial y el main los une)
import concurrent.futures

def suma_parcial(numeros):
    # Cada hilo suma su trozo y lo devuelve con return
    return sum(numeros)

if __name__ == "__main__":
    lista = list(range(1, 1000001))   # 1..1.000.000 (el 1.000.001 no entra)
    tam = len(lista) // 4             # 250.000 elementos por parte
    # Troceado con slicing: [0:250000], [250000:500000], ...
    # OJO: solo es exacto porque 1.000.000 es divisible entre 4. Si no lo fuera,
    # los últimos elementos se perderían (habría que dar el resto a la última parte).
    partes = [lista[i * tam:(i + 1) * tam] for i in range(4)]

    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        futuros = [executor.submit(suma_parcial, parte) for parte in partes]  # pág. 38
        parciales = [f.result() for f in futuros]                             # pág. 38

    print(f"Sumas parciales: {parciales}")
    # El main suma los parciales: n(n+1)/2 = 500000500000
    print(f"Suma total: {sum(parciales)}")