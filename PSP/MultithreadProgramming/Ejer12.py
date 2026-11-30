# EJERCICIO 12 - Un hilo espera a que la lista tenga >= 5 elementos; otro añade 1 por segundo
# BUSCA EN LA TEORÍA:
#   Condition (wait / notify)        -> pág. 56
#   Condition con with               -> pág. 60-61 (es casi este ejercicio)
#   Por qué un "while" y no un "if"  -> pág. 57 y 60 (se vuelve a comprobar la condición al despertar)
import threading
import time

lista = []                              # Estado compartido
condicion = threading.Condition()       # Lleva un lock interno incorporado (pág. 56)

def esperar_lista():
    nombre = threading.current_thread().name
    with condicion:                     # Hay que tener el lock para usar wait() (pág. 56)
        while len(lista) < 5:           # WHILE: al despertar se comprueba otra vez la condición (pág. 60)
            print(f"[{nombre}] La lista tiene {len(lista)} elementos, esperando...")
            # wait(): libera el lock y bloquea el hilo hasta que alguien haga notify().
            # Al despertar, recupera el lock solo (pág. 56)
            condicion.wait()
        print(f"[{nombre}] ¡La lista ya tiene 5 elementos!: {lista}")

def anadir_elementos():
    for i in range(1, 6):
        time.sleep(1)                   # Un elemento por segundo
        with condicion:                 # Hay que tener el lock para modificar y notificar (pág. 61)
            lista.append(i)
            print(f"[Añadidor] Añadido {i}. Notificando...")
            condicion.notify()          # notify(): despierta a UN hilo que esté en wait() (pág. 56)

if __name__ == "__main__":
    t1 = threading.Thread(target=esperar_lista, name="Esperador")
    t2 = threading.Thread(target=anadir_elementos, name="Añadidor")

    t1.start()
    t2.start()

    t1.join()
    t2.join()