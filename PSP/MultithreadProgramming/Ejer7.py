# EJERCICIO 7 - Carrera de 5 hilos: Lock para un solo ganador, Event para que el resto pare
# BUSCA EN LA TEORÍA:
#   Event (set / is_set / wait / clear) -> pág. 52-55 (sección 8.3)
#   Event como "bandera" entre hilos    -> pág. 74-75 (sección 9.2)
#   Lock y "with lock"                  -> pág. 41 y 45
#   global                              -> pág. 42
import threading
import time
import random

lock = threading.Lock()                    # Garantiza que solo UN hilo se declare ganador
carrera_terminada = threading.Event()      # Bandera: False = carrera en marcha, True = ya hay ganador (pág. 52)
ganador = None                             # Guardará el id del ganador

def corredor(id):
    global ganador                         # Vamos a asignarle valor -> global (pág. 42)
    pasos = 0
    # is_set() devuelve True si la bandera está levantada (pág. 52).
    # Mientras nadie haya ganado, el corredor sigue corriendo.
    while not carrera_terminada.is_set():
        pasos += random.randint(1, 10)     # Avanza entre 1 y 10 pasos
        print(f"Corredor {id} lleva {pasos} pasos")

        if pasos >= 100:                   # Ha llegado a la meta
            with lock:                     # Entran de uno en uno: evita dos ganadores a la vez
                # Doble comprobación: si otro llegó un instante antes, la bandera ya está puesta
                if not carrera_terminada.is_set():
                    ganador = id
                    carrera_terminada.set()  # set(): levanta la bandera -> el resto sale de su while (pág. 52)
                    print(f"\n*** ¡El corredor {id} ha ganado la carrera! ***\n")
            break                          # Este corredor ya no sigue

        time.sleep(random.uniform(0.05, 0.2))  # Pausa corta entre turnos

if __name__ == "__main__":
    hilos = [threading.Thread(target=corredor, args=(i,)) for i in range(1, 6)]  # 5 corredores

    for h in hilos:
        h.start()
    for h in hilos:
        h.join()

    print(f"Carrera terminada. Ganador: corredor {ganador}")