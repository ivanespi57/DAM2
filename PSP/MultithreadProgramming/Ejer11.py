# EJERCICIO 11 - countdown(n) recursivo que adquiere el mismo RLock en cada nivel
# BUSCA EN LA TEORÍA:
#   RLock (reentrante, contador interno) -> pág. 47
#   RLock con with y recursión           -> pág. 50-51 (es casi este ejercicio)
#   Diferencia con Lock (deadlock)       -> pág. 41 (un Lock normal se bloquearía a sí mismo)
import threading
import time

# RLock: el MISMO hilo puede adquirirlo varias veces sin bloquearse. Cuenta cuántas veces
# lo ha adquirido y solo se libera del todo cuando ese contador vuelve a 0 (pág. 47).
# Con un Lock normal, la segunda llamada recursiva provocaría un deadlock (pág. 41).
rlock = threading.RLock()

def countdown(n):
    nombre = threading.current_thread().name
    with rlock:                    # En cada nivel de recursión se adquiere de nuevo (contador +1) (pág. 50)
        print(f"[{nombre}] {n}")
        time.sleep(0.5)            # Simula trabajo; mientras tanto el otro hilo espera
        if n > 1:
            countdown(n - 1)       # Llamada recursiva: adquiere el rlock otra vez SIN bloquearse
        print(f"[{nombre}] libera el nivel {n}")  # Al salir del with, el contador baja en 1
    # El rlock queda realmente libre solo cuando se sale del primer nivel

if __name__ == "__main__":
    t1 = threading.Thread(target=countdown, args=(3,), name="Hilo-A")
    t2 = threading.Thread(target=countdown, args=(5,), name="Hilo-B")

    t1.start()
    t2.start()

    t1.join()
    t2.join()

    # Comprobación: la salida de Hilo-A y Hilo-B NO se mezcla. Uno acaba completo (3..1)
    # y solo entonces entra el otro. Y ninguno se bloquea a sí mismo.
    print("Fin del programa")