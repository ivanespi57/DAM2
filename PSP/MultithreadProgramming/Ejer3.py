# EJERCICIO 3 - Dos hilos incrementan un contador global 5 veces cada uno, con Lock
# BUSCA EN LA TEORÍA:
#   Lock y "with lock"            -> pág. 41 (con with es la forma recomendada)
#   Ejemplo contador con with     -> pág. 45-46
#   Variable global + Lock        -> pág. 72-73 (sección 9.1, es casi este ejercicio)
#   Por qué se usa "global"       -> pág. 42 (si no, Python lo trata como variable local)
import threading

counter = 0                # Variable global COMPARTIDA entre los hilos
lock = threading.Lock()    # Lock para exclusión mutua (pág. 41)

def increment():
    global counter         # Necesario porque MODIFICAMOS counter (pág. 42).
                           # lock no lo necesita: solo lo usamos, no lo reasignamos.
    for _ in range(5):
        with lock:         # Hace acquire() al entrar y release() al salir, aunque haya error (pág. 41)
            counter += 1   # SECCIÓN CRÍTICA: solo un hilo a la vez

if __name__ == "__main__":
    t1 = threading.Thread(target=increment)
    t2 = threading.Thread(target=increment)

    t1.start()
    t2.start()

    t1.join()
    t2.join()

    # 2 hilos x 5 incrementos = 10 (pág. 73: "should be 10")
    print(f"Valor final del contador: {counter}")