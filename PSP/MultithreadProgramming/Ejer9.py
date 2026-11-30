# EJERCICIO 9 - 5 hilos usan un recurso (impresora), pero solo 2 a la vez (Semaphore(2))
# BUSCA EN LA TEORÍA:
#   Semaphore (contador, acquire/release) -> pág. 62
#   Semaphore con with                    -> pág. 65-66 (es casi este ejercicio)
#   Semaphore manual con try/finally      -> pág. 63-64
import threading
import time

# Semáforo inicializado a 2: hay 2 "plazas". Cada acquire() resta 1 y cada release() suma 1.
# Si el contador es 0, el hilo que llega se bloquea hasta que otro libere (pág. 62)
semaforo = threading.Semaphore(2)

def usar_impresora(id):
    print(f"[Hilo {id}] esperando turno...")
    with semaforo:                          # Hace acquire() al entrar y release() al salir (pág. 65)
        print(f"[Hilo {id}] USANDO la impresora")
        time.sleep(3)                       # Simula usarla 3 segundos
        print(f"[Hilo {id}] termina de usar la impresora")
    # Al salir del with se libera la plaza y entra otro hilo que esperaba

if __name__ == "__main__":
    inicio = time.time()
    hilos = [threading.Thread(target=usar_impresora, args=(i,)) for i in range(1, 6)]  # 5 hilos

    for h in hilos:
        h.start()
    for h in hilos:
        h.join()

    # Resultado esperado: 5 hilos de 2 en 2 = 3 tandas x 3 s = ~9 s
    print(f"Tiempo total: {time.time() - inicio:.1f} s")