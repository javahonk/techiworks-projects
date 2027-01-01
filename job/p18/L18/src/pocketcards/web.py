from datetime import date

from flask import Flask, render_template, request

from pocketcards.rules import choose_cards, is_right
from pocketcards.storage import load_cards, make_first_cards, save_cards

app = Flask(__name__)


@app.get("/")
def show_card():
    today = date.today()
    waiting = [card for card in load_cards(today) if card.due(today)]
    if not waiting:
        return render_template("done.html")
    card = choose_cards(waiting, 1)[0]
    return render_template("card.html", card=card, left=len(waiting))


@app.post("/answer")
def check_answer():
    today = date.today()
    front = request.form["front"]
    guess = request.form["guess"].strip()
    found = [card for card in load_cards(today) if card.front == front]
    if not found:
        return "I do not know this card.", 404
    card = found[0]
    right = is_right(guess, card.back)
    if card.due(today):
        if right:
            card.right(today)
        else:
            card.wrong(guess, today)
        save_cards([card])
    return render_template("answer.html", card=card, guess=guess, right=right)


@app.get("/api/cards")
def list_cards():
    cards = []
    for card in load_cards(date.today()):
        cards.append(
            {
                "front": card.front,
                "back": card.back,
                "box": card.box,
                "day": card.day.isoformat(),
            }
        )
    return cards


def main():
    make_first_cards()
    app.run(host="0.0.0.0", port=8000)
