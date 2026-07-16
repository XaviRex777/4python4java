import random

# Contador de las veces que sale el número 1
contador = 0

# Lanzar el dado 50 veces
for i in range(1, 51):

    dado = random.randint(1, 6)

    print("Lanzamiento", i, ":", dado)

    if dado == 1:
        contador = contador + 1

print("\nEl número 1 salió", contador, "veces.")
