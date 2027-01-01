from datetime import date

import pytest

from pocketcards import storage

MONDAY = date(2030, 3, 4)


@pytest.fixture(autouse=True)
def own_folder(tmp_path, monkeypatch):
    monkeypatch.setattr(storage, "CARDS_FILE", tmp_path / "cards.csv")
    monkeypatch.setattr(storage, "PROGRESS_FILE", tmp_path / "progress.json")
    storage.CARDS_FILE.write_text(
        "front,back\nMaine,Augusta\n212 °F,water boils\n", encoding="utf-8"
    )


def test_first_start_has_all_cards_in_box_1():
    cards = storage.load_cards(MONDAY)
    assert [card.front for card in cards] == ["Maine", "212 °F"]
    assert [card.box for card in cards] == [1, 1]


def test_saved_cards_come_back():
    cards = storage.load_cards(MONDAY)
    cards[0].right(MONDAY)
    cards[1].wrong("boiling", MONDAY)
    storage.save_cards(cards)
    assert storage.load_cards(MONDAY) == cards
