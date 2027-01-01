print("Pocket Cards")
name = input("Your name: ")
print(f"Hola, {name}!")
print()

# one card: the word and its meaning
word = "la cuenta"
meaning = "the bill"

print(word)
answer = input("In English: ")
guess = answer.strip().lower()

if guess == meaning:
    print("Right!")
elif guess == "":
    print(f"No answer. The card: {meaning}")
else:
    print(f"Not quite. The card: {meaning}")
