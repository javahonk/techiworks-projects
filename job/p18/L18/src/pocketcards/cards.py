import json
from datetime import date

from rich.console import Console
from rich.markup import escape
from rich.table import Table

from pocketcards.rules import LAST_BOX, choose_cards, is_right
from pocketcards.storage import CARDS_FILE, load_cards, make_first_cards, save_cards

ROUNDS = 3
console = Console()


def ask_number(question, most):
    while True:
        text = input(question)
        try:
            number = int(text)
        except ValueError:
            print(f"'{text}' is not a whole number.")
            continue
        if 1 <= number <= most:
            return number
        print(f"Please type a number from 1 to {most}.")


def ask(question):
    print()
    print(question)
    return input("Your answer: ").strip()


def play(deck, direction, today):
    lap = 1
    while deck and lap <= ROUNDS:
        wrong = []
        for number, card in enumerate(deck, start=1):
            question, solution = card.sides(direction)
            guess = ask(f"Round {lap}, {number} of {len(deck)}: {question}")
            if is_right(guess, solution):
                console.print("Right!", style="bold green")
                if lap == 1:
                    card.right(today)
            else:
                console.print(f"Not quite. The card: {escape(solution)}", style="bold red")
                card.wrong(guess, today)
                wrong.append(card)
            save_cards(deck)
        deck = wrong
        lap += 1


def show_boxes(cards):
    table = Table(title="Your boxes")
    table.add_column("Box", style="cyan")
    table.add_column("Cards")
    for box in range(1, LAST_BOX + 1):
        fronts = [card.front for card in cards if card.box == box]
        table.add_row(str(box), escape(", ".join(fronts)))
    console.print()
    console.print(table)


def misses_of(card):
    return card.misses


def show_hardest(cards):
    hard = [card for card in cards if card.misses > 0]
    if not hard:
        return
    table = Table(title="Your hardest cards")
    table.add_column("Card")
    table.add_column("Missed", style="red", justify="right")
    table.add_column("You typed", style="dim")
    for card in sorted(hard, key=misses_of, reverse=True)[:5]:
        typed = ", ".join(card.typed[-3:])
        table.add_row(escape(card.front), str(card.misses), escape(typed))
    console.print()
    console.print(table)


def show_next(cards):
    days = [card.day for card in cards]
    first = min(days)
    print()
    print("Nothing more is due today.")
    print(f"Next time: {first:%A, %B %d}. Cards on that day: {days.count(first)}")


def main():
    make_first_cards()
    today = date.today()
    try:
        cards = load_cards(today)
    except FileNotFoundError:
        print(f"I cannot find {CARDS_FILE}")
        return
    except json.JSONDecodeError as error:
        print(f"progress.json is broken: {error}")
        print("Give it another name and start again.")
        return
    if not cards:
        print("There are no cards in cards.csv yet.")
        return
    print("Pocket Cards")
    name = input("Your name: ")
    print(f"Hello, {name}!")
    while True:
        waiting = [card for card in cards if card.due(today)]
        if not waiting:
            show_next(cards)
            break
        print()
        print(f"Due today: {len(waiting)} of {len(cards)} cards.")
        print("1: Front to back")
        print("2: Back to front")
        direction = ask_number("Your choice: ", 2)
        count = ask_number(f"How many cards (1 to {len(waiting)}): ", len(waiting))
        play(choose_cards(waiting, count), direction, today)
        show_boxes(cards)
        show_hardest(cards)
        print()
        again = input("Once more? (y/n): ").strip().lower()
        if again != "y":
            break
    print("Bye!")


if __name__ == "__main__":
    main()
