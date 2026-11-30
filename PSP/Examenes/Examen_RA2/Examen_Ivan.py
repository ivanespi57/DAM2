from Ejer3 import lock
import random
import threading                               
import queue
import time   

lock = threading.Lock()                

cola = queue.Queue(maxsize=5)

def panadero(id): 
    for i in range(3, 9):
        CantPan = 0
        CantPan += random.randint(3, 9)              
        idPan = 0
        for j in range(CantPan):
            idPan += 1
            pan = f"Pan caliente #{idPan}"
            cola.put(pan)      
            print(f"[PANADERO] Empiezo a hornear panes. Hoy haré {CantPan} panes")
            print(f"[PANADERO] Dejó en la cesta: {pan} {cola.qsize()}/5")
            time.sleep(random.uniform(0.5, 2))

def pastelero(id):
    for i in range(4, 10):
        CantTart = 0        
        CantTart += random.randint(3, 9)
        idTart = 0
        for j in range(CantTart): 
            idTart += 1
            tarta = f"Tarta fría #{idTart}"
            cola.put(tarta)      
            print(f"[PANADERO] Empiezo a preparar las tartas. Hoy haré {CantTart} tartas")
            print(f"[PANADERO] Dejó en la cesta: {tarta} {cola.qsize()}/5")
            time.sleep(random.uniform(0.5, 2))

def consumidor(id):
    for i in range(1,4):
        with lock:            
            item = cola.get()
            print(f"[Cliente {id}] Me acerco al mostrador. Productos que pido: {item}")
            print(f"    [Mostrador] Productos en la cesta: {cola.qsize()}/5")
            print(f"{list(cola.queue)}")
            time.sleep(random.uniform(3, 3))
            cola.task_done()

if __name__ == "__main__":
    print("[INICIO] MyBakery está abierto")

    p1 = threading.Thread(target=panadero, args=(1,))
    p2 = threading.Thread(target=pastelero, args=(2,))
    c1 = threading.Thread(target=consumidor, args=(1,))
    c2 = threading.Thread(target=consumidor, args=(2,))
    c3 = threading.Thread(target=consumidor, args=(3,))

    p1.start()
    p2.start()
    c1.start()
    c2.start()
    c3.start()

    p1.join()
    p2.join()
    c1.join()
    c2.join()
    c3.join()

    print("[FIN] MyBakery está cerrado y todos los clientes han sido atendidos")
    