# EJERCICIO 13 - Problema Lectores-Escritor: varios lectores a la vez, el escritor en exclusiva
# BUSCA EN LA TEORÍA:
#   Descripción del problema       -> pág. 83
#   Recursos necesarios            -> pág. 84 (db_lock, counter_lock, readers_count)
#   Código completo de la solución -> pág. 85-89 (este ejercicio es ese código)
#   Lock / with lock               -> pág. 41 y 45
import threading
import time

database = "Datos iniciales"      # Recurso compartido ("la base de datos") (pág. 85)

db_lock = threading.Lock()        # Exclusión mutua para el ESCRITOR (pág. 84)
counter_lock = threading.Lock()   # Protege el contador de lectores (pág. 84)
readers_count = 0                 # Cuántos lectores hay dentro ahora mismo (pág. 84)

def lector(id):
    global readers_count          # Lo modificamos -> global (pág. 42)

    with counter_lock:            # Solo un lector a la vez toca el contador
        readers_count += 1
        if readers_count == 1:
            db_lock.acquire()     # El PRIMER lector bloquea la base de datos a los escritores (pág. 86)

    # --- Lectura: aquí pueden estar varios lectores a la vez, no hay lock ---
    print(f"[Lector {id}] Leyendo: {database} (lectores dentro: {readers_count})")
    time.sleep(1)
    # --- Fin de lectura ---

    with counter_lock:
        readers_count -= 1
        if readers_count == 0:
            db_lock.release()     # El ÚLTIMO lector abre la puerta al escritor (pág. 84 y 86)
    print(f"[Lector {id}] Ha terminado de leer.")

def escritor(id):
    global database               # Vamos a reasignarla -> global
    print(f"  [Escritor {id}] Intentando acceder para escribir...")
    with db_lock:                 # El escritor necesita acceso EXCLUSIVO: espera a que no haya lectores (pág. 87)
        print(f"  [Escritor {id}] Escribiendo nuevos datos...")
        database = f"Datos modificados por el escritor {id}"
        time.sleep(2)             # Escribir es lento
        print(f"  [Escritor {id}] Ha terminado de escribir.")

if __name__ == "__main__":
    hilos = []

    # 3 lectores iniciales (ids 1, 2, 3)
    for i in range(1, 4):
        hilos.append(threading.Thread(target=lector, args=(i,)))

    # 1 escritor (posición 3 de la lista)
    hilos.append(threading.Thread(target=escritor, args=(1,)))

    # 2 lectores que llegarán tarde (ids 4 y 5): se crean ahora pero se arrancan después (pág. 88)
    for i in range(4, 6):
        hilos.append(threading.Thread(target=lector, args=(i,)))

    # Se arrancan los 3 lectores y el escritor (índices 0 a 3) (pág. 89)
    for i in range(4):
        hilos[i].start()

    time.sleep(2)  # Pausa: los dos lectores "llegan tarde"; el escritor ya está esperando o escribiendo

    hilos[4].start()
    hilos[5].start()

    for t in hilos:
        t.join()

    print("--- Todos los hilos han terminado. ---")
    print(f"Estado final de la base de datos: {database}")