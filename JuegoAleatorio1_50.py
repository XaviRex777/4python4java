import random
# libreria random sive para generar números aleatorios
# El computador genera un número aleatorio entre 1 y 50
numero_secreto = random.randint(1, 50)

# Número máximo de intentos
intentos = 5

print("===================================")
print("   JUEGO: ADIVINA EL NÚMERO")
print("===================================")
print("Debes adivinar un número entre 1 y 50.")
print("Tienes", intentos, "oportunidades.")

# Ciclo para los 5 intentos
for i in range(1, intentos + 1):

    numero = int(input(f"\nIntento {i}: Ingrese un número: "))

    if numero == numero_secreto:
        print("¡Felicidades! Adivinaste el número.")
        break

    elif numero < numero_secreto:
        print("El número secreto es MAYOR.")

    else:
        print("El número secreto es MENOR.")

# Si terminó el ciclo sin acertar != significa es diferente de
if numero != numero_secreto:
    print("\nSe acabaron los intentos.")
    print("El número era:", numero_secreto)
