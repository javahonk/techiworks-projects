print("Pocket Cards")
name = input("Your name: ")
print(f"Hola, {name}!")
print()

points = 0

print("la cuenta")
guess = input("In English: ").strip().lower()
if guess == "the bill":
    print("Right!")
    points += 1
else:
    print("Not quite. The card: the bill")

print("el billete")
guess = input("In English: ").strip().lower()
if guess == "the ticket":
    print("Right!")
    points += 1
else:
    print("Not quite. The card: the ticket")

print("la salida")
guess = input("In English: ").strip().lower()
if guess == "the exit":
    print("Right!")
    points += 1
else:
    print("Not quite. The card: the exit")

percent = round(points / 3 * 100)
print()
print(f"{points} of 3 right, {percent} %")

daily = int(input("New words a day: "))
print(f"In 30 days: {daily * 30} words")
