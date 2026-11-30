# EJERCICIO 15 - Tres hilos guardan su número en threading.local() y comprueban que nadie lo pisa
# BUSCA EN LA TEORÍA:
#   Thread Local Storage (threading.local()) -> pág. 28-30 (sección 5.3, es casi este ejercicio)
#   Nombre del hilo actual                   -> pág. 21
import threading
import time
import random

# Objeto local: es UNA sola variable global, pero cada hilo ve su PROPIA copia de los
# atributos que le añada (pág. 28-29). Piénsalo como una "taquilla" por hilo.
datos_locales = threading.local()

def tarea(numero):
    nombre = threading.current_thread().name

    # Cada hilo guarda su número en SU copia (atributo creado dinámicamente) (pág. 29)
    datos_locales.mi_numero = numero
    print(f"[{nombre}] He guardado mi número: {datos_locales.mi_numero}")

    # Espera aleatoria: da tiempo a que los otros hilos guarden el suyo.
    # Si el valor fuera una variable global normal, aquí se pisaría (pág. 29)
    time.sleep(random.uniform(0.1, 1))

    # Recuperamos el valor: debe seguir siendo el nuestro (pág. 30)
    valor_recuperado = datos_locales.mi_numero
    print(f"[{nombre}] Recupero mi número: {valor_recuperado}")

    # Verificación de aislamiento (pág. 30)
    if valor_recuperado == numero:
        print(f"[{nombre}] Verificado: mi valor no ha sido sobrescrito.")
    else:
        print(f"[{nombre}] ERROR: mi valor ha sido modificado por otro hilo.")

if __name__ == "__main__":
    hilos = []
    for i in range(1, 4):
        # Cada hilo recibe un número distinto: 10, 20, 30
        t = threading.Thread(target=tarea, args=(i * 10,), name=f"Hilo-{i}")
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Main: todos los hilos han terminado.")