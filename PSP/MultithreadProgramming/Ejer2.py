# EJERCICIO 2 - Un productor genera 5 números y un consumidor los procesa con Queue
# BUSCA EN LA TEORÍA:
#   Queue (put/get)               -> pág. 76-79 (sección 9.3)
#   Por qué Queue y no globales   -> pág. 71 (la Queue sincroniza sola)
#   Problema productor-consumidor -> pág. 81
import threading
import queue
import time

# Cola FIFO thread-safe. Sin maxsize = sin límite (pág. 76).
# No necesita Lock: gestiona la sincronización internamente (pág. 71)
q = queue.Queue()

def productor():
    for i in range(1, 6):  # Genera 5 números: 1, 2, 3, 4, 5
        print(f"Productor: genera {i}")
        q.put(i)           # put(): mete el elemento en la cola (pág. 76)
        time.sleep(0.5)    # Simula tiempo de producción

def consumidor():
    for _ in range(5):     # Sabe que son 5 (como el range(3) del consumidor de la pág. 78)
        n = q.get()        # get(): si la cola está vacía, el hilo se BLOQUEA hasta que haya algo (pág. 76)
        print(f"Consumidor: procesa {n} -> {n * 2}")  # "Procesar" = duplicar
        time.sleep(1)      # Simula tiempo de proceso

if __name__ == "__main__":
    tp = threading.Thread(target=productor)
    tc = threading.Thread(target=consumidor)

    tp.start()
    tc.start()

    # join(): el main espera a que ambos terminen (pág. 13)
    tp.join()
    tc.join()

    print("Fin del programa")