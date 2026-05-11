package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Model {

    public static final int rows = 4;
    public static final int cols = 4;
    private static final int total = rows * cols; // 16 cartas, 8 parejas

    private static final String[] symbols = {
            "🍎", "🍌", "🍇", "🍓", "🍒", "🍑", "🥝", "🍉"
    };

    private final List<Card> cards;
    private Card firstSelected;
    private Card secondSelected;
    private int matchesFound;

    public Model() {
        cards = new ArrayList<>(total);
        matchesFound = 0;
        firstSelected  = null;
        secondSelected = null;
        initBoard();
    }

    // starts game, show cards

    private void initBoard() {
        for (String symbol : symbols) {
            cards.add(new Card(symbol));
            cards.add(new Card(symbol)); // cada símbolo aparece 2 veces
        }
        Collections.shuffle(cards); // waaay easier than Random
    }

    /**
     * selección de cartas
     * 1. selecciona la carta en la posición dada.
     * 2. devuelve false si la selección no es válida
     */
    public boolean selectCard(int index) {
        if (secondSelected != null) return false;

        Card card = cards.get(index);
        if (card.isMatched() || card.isFaceUp()) return false;

        card.flip();

        if (firstSelected == null) {
            firstSelected = card;
        } else {
            secondSelected = card;
        }
        return true;
    }

    /**
     * 1. comprueba si las dos cartas seleccionadas son  pareja
     */
    public boolean checkMatch() {
        if (firstSelected == null || secondSelected == null) return false;

        boolean match = firstSelected.getSymbol().equals(secondSelected.getSymbol());

        if (match) {
            firstSelected.setMatched();
            secondSelected.setMatched();
            matchesFound++;
        } else {
            firstSelected.flip(); // boca abajo de nuevo
            secondSelected.flip();
        }

        firstSelected  = null;
        secondSelected = null;
        return match;
    }

    public boolean isGameOver() {
        return matchesFound == symbols.length;
    }

    // getterz

    public List<Card> getCards()        { return cards; }
    public int getMatchesFound()        { return matchesFound; }
    public boolean hasTwoSelected()     { return secondSelected != null; }
    public Card getFirstSelected()      { return firstSelected; }
    public Card getSecondSelected()     { return secondSelected; }
}

