package org.example;

public class Card {

    private final String symbol;
    private boolean faceUp;
    private boolean matched;

    public Card(String symbol) {
        this.symbol = symbol;
        this.faceUp  = false;
        this.matched = false;
    }

    public String getSymbol()   { return symbol; }
    public boolean isFaceUp()   { return faceUp; }
    public boolean isMatched()  { return matched; }

    public void flip()          { faceUp = !faceUp; }
    public void setMatched()    { matched = true; faceUp = true; }
}

