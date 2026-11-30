# EJERCICIO 1 - Tres hilos con start() y luego con run(), comparando tiempos
# BUSCA EN LA TEORÍA:
#   start()          -> pág. 14-16 (sección 4.1)
#   run()            -> pág. 17-19 (sección 4.2)
#   join()           -> pág. 13 (lista de métodos)
#   active_count()   -> pág. 21 (sección 5, propiedades)
import threading
import time

def my_message(message, times):
    # Función que ejecuta cada hilo: imprime un mensaje "times" veces.
    # Es la misma función de la teoría (pág. 14 y 17).
    for _ in range(times):
        print(message)
        time.sleep(1)  # Simula trabajo; el hilo queda en "Timed Waiting" (pág. 10)

if __name__ == '__main__':
    # Se crean los hilos: target = función a ejecutar, args = tupla de argumentos (pág. 15)
    t1 = threading.Thread(target=my_message, args=("Hilo 1", 3))  # 3 s
    t2 = threading.Thread(target=my_message, args=("Hilo 2", 5))  # 5 s
    t3 = threading.Thread(target=my_message, args=("Hilo 3", 7))  # 7 s
    inicio_start = time.time()

    # start(): crea un hilo NUEVO por cada llamada y ejecuta run() en él.
    # El main sigue sin esperar -> hay concurrencia (pág. 14)
    t1.start()
    t2.start()
    t3.start()
    # active_count(): hilos vivos = main + 3 hilos = 4 (pág. 21)
    print(f"Hilos activos: {threading.active_count()}")

    # join(): el main espera a que termine cada hilo (pág. 13)
    t1.join()
    t2.join()
    t3.join()
    tiempo_start = time.time() - inicio_start
    # Tarda ~7 s: el máximo de los tres (3, 5, 7), porque van a la vez
    print(f"Terminado con start(). Tiempo total: {tiempo_start:.2f} s")

    # Segunda parte: hilos NUEVOS (un hilo no se puede arrancar dos veces)
    t4 = threading.Thread(target=my_message, args=("Hilo 1", 3))
    t5 = threading.Thread(target=my_message, args=("Hilo 2", 5))
    t6 = threading.Thread(target=my_message, args=("Hilo 3", 7))
    inicio_run = time.time()

    # run(): NO crea hilo nuevo, ejecuta la función en el hilo main,
    # bloqueándolo -> todo es secuencial, sin concurrencia (pág. 17)
    t4.run()
    t5.run()
    t6.run()
    tiempo_run = time.time() - inicio_run

    # Aquí solo queda el main vivo -> 1 (los hilos nunca se crearon de verdad)
    print(f"Hilos activos: {threading.active_count()}")
    # Tarda ~15 s: la SUMA (3+5+7). Compárese con la teoría: 5 s vs 8 s (pág. 16 y 19)
    print(f"Terminado con run(). Tiempo total: {tiempo_run:.2f} s")
    print(f"Diferencia entre los dos tiempos: {tiempo_run - tiempo_start:.2f} s")