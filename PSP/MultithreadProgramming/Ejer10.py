# EJERCICIO 10 - 4 hilos hacen la fase 1 (tiempos distintos); nadie empieza la fase 2 hasta que acaben todos
# BUSCA EN LA TEORÍA:
#   Barrier, wait() y su valor de retorno -> pág. 67-68 (sección 8.6)
#   Hilo "líder" (wait() == 0)            -> pág. 68 (variable "arrival")
#   BrokenBarrierError                    -> pág. 67 (abort) y 68 (try/except)
import threading
import time

# Barrera para 4 hilos ("parties"): hasta que no llamen a wait() los 4, nadie pasa (pág. 67)
barrera = threading.Barrier(4)

# CAMBIO respecto a la versión de la teoría: segunda barrera para garantizar que el
# resumen se imprime ANTES de que cualquier hilo empiece la fase 2.
# Sin ella, otros hilos pueden imprimir "Fase 2" antes que el resumen.
barrera_resumen = threading.Barrier(4)

def trabajador(id, tiempo_fase1):
    print(f"[Hilo {id}] Fase 1: trabajando ({tiempo_fase1}s)...")
    time.sleep(tiempo_fase1)                 # Cada hilo tarda un tiempo distinto
    print(f"[Hilo {id}] Fase 1 terminada. Esperando en la barrera...")

    try:                                     # Por si la barrera se rompe (pág. 68)
        # wait(): se bloquea hasta que lleguen los 4. Devuelve un índice 0..3;
        # el 0 lo recibe el primero en llegar (pág. 68)
        llegada = barrera.wait()

        # Solo el hilo con índice 0 imprime el resumen -> sale UNA sola vez
        if llegada == 0:
            print("\n>>> Resumen: los 4 hilos han terminado la Fase 1. Empieza la Fase 2.\n")

        # Segunda barrera: nadie sigue hasta que el resumen ya se haya impreso
        barrera_resumen.wait()

        print(f"[Hilo {id}] Fase 2: empezando...")
    except threading.BrokenBarrierError:
        print(f"[Hilo {id}] Error: la barrera se ha roto.")

if __name__ == "__main__":
    hilos = []
    for i in range(4):
        # Tiempos de fase 1: 1, 2, 3 y 4 segundos
        t = threading.Thread(target=trabajador, args=(i + 1, i + 1))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("\nPrograma principal terminado.")