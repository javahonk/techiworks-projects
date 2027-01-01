import random
from dataclasses import dataclass, field
from datetime import date, timedelta

LAST_BOX = 5
DAYS = {1: 1, 2: 2, 3: 4, 4: 8, 5: 16}


@dataclass
class Card:
    front: str
    back: str
    day: date
    box: int = 1
    misses: int = 0
    typed: list[str] = field(default_factory=list)

    def due(self, today):
        return self.day <= today

    def right(self, today):
        self.box = min(self.box + 1, LAST_BOX)
        self.day = today + timedelta(days=DAYS[self.box])

    def wrong(self, guess, today):
        self.box = 1
        self.day = today + timedelta(days=DAYS[self.box])
        self.misses += 1
        if guess:
            self.typed.append(guess)

    def sides(self, direction):
        if direction == 2:
            return self.back, self.front
        return self.front, self.back


def is_right(guess, solution):
    return guess.strip().lower() == solution.strip().lower()


def box_of(card):
    return card.box


def choose_cards(cards, count):
    deck = cards.copy()
    random.shuffle(deck)
    deck.sort(key=box_of)
    return deck[:count]
