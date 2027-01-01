from datetime import date

import pytest

from pocketcards.rules import Card, choose_cards, is_right

MONDAY = date(2030, 3, 4)
WEDNESDAY = date(2030, 3, 6)
THURSDAY = date(2030, 3, 7)


def test_right_answer_moves_the_card_on():
    card = Card("Maine", "Augusta", MONDAY)
    card.right(MONDAY)
    assert card.box == 2
    assert card.day == WEDNESDAY


def test_missed_day_is_still_due():
    card = Card("Maine", "Augusta", WEDNESDAY)
    assert not card.due(MONDAY)
    assert card.due(WEDNESDAY)
    assert card.due(THURSDAY)


def test_wrong_answer_goes_back_to_box_1():
    card = Card("Maine", "Augusta", MONDAY, box=4)
    card.wrong("Agusta", MONDAY)
    assert card.box == 1
    assert card.misses == 1
    assert card.typed == ["Agusta"]


@pytest.mark.parametrize("guess", ["Des Moines", "DES MOINES", "  des moines "])
def test_these_answers_are_right(guess):
    assert is_right(guess, "Des Moines")


@pytest.mark.parametrize("guess", ["", "Moines", "Des Moins"])
def test_these_answers_are_wrong(guess):
    assert not is_right(guess, "Des Moines")


@pytest.mark.parametrize("box, days", [(1, 2), (2, 4), (3, 8), (4, 16), (5, 16)])
def test_pause_after_a_right_answer(box, days):
    card = Card("Maine", "Augusta", MONDAY, box=box)
    card.right(MONDAY)
    assert (card.day - MONDAY).days == days


def test_hard_cards_come_first():
    easy = Card("Iowa", "Des Moines", MONDAY, box=3)
    hard = Card("Maine", "Augusta", MONDAY, box=1)
    assert choose_cards([easy, hard], 1) == [hard]
