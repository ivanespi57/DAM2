# EJERCICIO 6 - Tres hilos escriben en el mismo log.txt con Lock y contador global de líneas
# BUSCA EN LA TEORÍA:
#   Lock y "with lock"       -> pág. 41 y 45
#   Recurso compartido (aquí el archivo) -> pág. 7 (los hilos comparten recursos del SO, p. ej. ficheros abiertos)
#   global                   -> pág. 42
#   Nombre del hilo          -> pág. 21 (threading.current_thread().name)
import threading
import time
import random

lock = threading.Lock()   # Un solo lock protege a la vez el contador Y la escritura
contador_lineas = 0       # Contador GLOBAL: numera cada línea de forma única entre todos los hilos

def escribir_mensajes():
    global contador_lineas                       # Lo modificamos -> global (pág. 42)
    nombre = threading.current_thread().name     # Nombre del hilo actual (pág. 21)
    for i in range(1, 6):                        # Cada hilo escribe 5 mensajes
        with lock:                               # Solo un hilo a la vez entra aquí (pág. 41)
            contador_lineas += 1                 # Incremento DENTRO del lock: si no, dos hilos podrían tener el mismo número
            # Modo "a" = append: añade al final sin borrar lo anterior
            with open("log.txt", "a", encoding="utf-8") as f:
                f.write(f"{contador_lineas} - [{nombre}] Mensaje {i}\n")
        # La pausa va FUERA del lock: así no bloqueamos a los demás mientras "trabajamos"
        time.sleep(random.uniform(0.1, 0.5))     # Pausa aleatoria = simula trabajo

if __name__ == "__main__":
    # Modo "w" vacía el archivo, para no mezclar con ejecuciones anteriores
    open("log.txt", "w").close()

    # 3 hilos con nombre propio Hilo-1, Hilo-2, Hilo-3 (name= en el constructor, pág. 21)
    hilos = [threading.Thread(target=escribir_mensajes, name=f"Hilo-{i}") for i in range(1, 4)]

    for h in hilos:
        h.start()
    for h in hilos:
        h.join()   # Esperamos a TODOS antes de leer el fichero (pág. 13)

    # Verificación: deben salir 15 líneas (3 hilos x 5), numeradas del 1 al 15
    print("Contenido de log.txt:\n")
    with open("log.txt", "r", encoding="utf-8") as f:
        print(f.read())