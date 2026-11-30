# EJERCICIO 8 - Dos productores (10 items c/u) y un consumidor (20 items) con Queue(maxsize=5)
# BUSCA EN LA TEORÍA:
#   Queue con maxsize, put() bloqueante -> pág. 76-77 (sección 9.3)
#   get() bloqueante, task_done()       -> pág. 76 y 78
#   Problema productor-consumidor       -> pág. 81
import threading
import queue
import time

# Cola con capacidad máxima de 5: si está llena, put() BLOQUEA al productor (pág. 76-77)
cola = queue.Queue(maxsize=5)

def productor(id):
    for i in range(1, 11):                 # Cada productor mete 10 items
        item = f"P{id}-{i}"                # Ej.: "P1-3" = 3er item del productor 1
        cola.put(item)                     # Se bloquea aquí si la cola está llena (pág. 77)
        print(f"[Productor {id}] ha puesto {item} (en cola: {cola.qsize()}/5)")  # qsize(): huecos ocupados (pág. 77)
        time.sleep(0.1)                    # Simula tiempo de fabricación

def consumidor():
    for _ in range(20):                    # 2 productores x 10 items = 20 (pág. 78 hace lo mismo con 3x3)
        item = cola.get()                  # Se bloquea aquí si la cola está vacía (pág. 78)
        print(f"[Consumidor] procesa {item}")
        time.sleep(0.3)                    # Consumir es más lento que producir -> la cola se llena y frena a los productores
        cola.task_done()                   # Avisa de que el item ya está procesado (pág. 76)

if __name__ == "__main__":
    p1 = threading.Thread(target=productor, args=(1,))
    p2 = threading.Thread(target=productor, args=(2,))
    c = threading.Thread(target=consumidor)

    p1.start()
    p2.start()
    c.start()

    p1.join()
    p2.join()
    c.join()

    print("El consumidor ha procesado los 20 items.")
    