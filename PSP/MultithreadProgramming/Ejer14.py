# EJERCICIO 14 - Clase Worker (hereda de Thread) + hilo monitor daemon con args y kwargs
# BUSCA EN LA TEORÍA:
#   Clase que hereda de Thread (__init__ y run) -> pág. 32-33 (sección 6)
#   daemon (y asignarlo ANTES de start)         -> pág. 22-24 (sección 5.1)
#   args y kwargs                               -> pág. 25-27 (sección 5.2)
#   enumerate() (lista de hilos vivos)          -> pág. 21
import threading
import time

class Worker(threading.Thread):
    def __init__(self, nombre, num_tareas):
        # super().__init__(): inicializa la clase padre Thread (pág. 32).
        # Aquí además le pasamos el nombre del hilo con name=
        super().__init__(name=nombre)
        self.num_tareas = num_tareas        # Atributo propio de nuestra clase

    def run(self):
        # run() se ejecuta AUTOMÁTICAMENTE cuando se llama a start() (pág. 32)
        for i in range(1, self.num_tareas + 1):
            print(f"[{self.name}] Tarea {i}/{self.num_tareas}")
            time.sleep(1)                   # Pausa entre tareas
        print(f"[{self.name}] Ha terminado todas sus tareas.")

def monitor(intervalo, etiqueta="MONITOR"):
    # Recibe los datos así (pág. 25-27):
    #   intervalo -> llega por args=(0.5,)  (posicional)
    #   etiqueta  -> llega por kwargs={"etiqueta": "MONITOR"}  (por nombre)
    while True:  # Bucle infinito: el hilo daemon no termina solo, muere cuando acaba el programa (pág. 22)
        # threading.enumerate(): lista de hilos vivos (pág. 21)
        print(f"[{etiqueta}] Hilos vivos: {[t.name for t in threading.enumerate()]}")
        time.sleep(intervalo)

if __name__ == "__main__":
    hilo_monitor = threading.Thread(
        target=monitor,
        args=(0.5,),                        # Tupla de argumentos posicionales (pág. 27)
        kwargs={"etiqueta": "MONITOR"},     # Diccionario de argumentos con nombre (pág. 27)
        name="Monitor"
    )
    # daemon = True: hilo de fondo; se corta al terminar el programa sin que el main lo espere (pág. 22).
    # IMPORTANTE: se asigna ANTES de start() (pág. 24)
    hilo_monitor.daemon = True
    hilo_monitor.start()

    # 3 workers con nº de tareas distinto
    workers = [
        Worker("Worker-1", 3),
        Worker("Worker-2", 4),
        Worker("Worker-3", 5),
    ]

    for w in workers:
        w.start()
    for w in workers:
        w.join()   # Solo esperamos a los workers (no daemon). Al monitor NO se le hace join (pág. 22)

    print("Programa principal terminado. El monitor se cerrará solo (daemon).")