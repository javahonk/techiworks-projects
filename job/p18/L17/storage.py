import csv
import json
from datetime import date
from pathlib import Path

from rules import Card

CARDS_FILE = Path(__file__).with_name("cards.csv")
PROGRESS_FILE = Path(__file__).with_name("progress.json")


def load_progress():
    try:
        with open(PROGRESS_FILE, encoding="utf-8") as file:
            progress = json.load(file)
    except FileNotFoundError:
        progress = {}
    for part in ("boxes", "misses", "due", "typed"):
        progress.setdefault(part, {})
    return progress


def make_card(front, back, progress, today):
    day = progress["due"].get(front, today.isoformat())
    return Card(
        front,
        back,
        date.fromisoformat(day),
        box=progress["boxes"].get(front, 1),
        misses=progress["misses"].get(front, 0),
        typed=progress["typed"].get(front, []),
    )


def load_cards(today):
    progress = load_progress()
    cards = []
    with open(CARDS_FILE, encoding="utf-8-sig", newline="") as file:
        rows = csv.DictReader(file)
        for row in rows:
            front = (row["front"] or "").strip()
            back = (row["back"] or "").strip()
            if front and back:
                cards.append(make_card(front, back, progress, today))
            else:
                print(f"Line {rows.line_num} is not complete, I leave it out.")
    return cards


def save_cards(cards):
    progress = load_progress()
    for card in cards:
        progress["boxes"][card.front] = card.box
        progress["misses"][card.front] = card.misses
        progress["due"][card.front] = card.day.isoformat()
        progress["typed"][card.front] = card.typed
    draft = PROGRESS_FILE.with_suffix(".tmp")
    with open(draft, "w", encoding="utf-8") as file:
        json.dump(progress, file, ensure_ascii=False, indent=2)
    draft.replace(PROGRESS_FILE)
