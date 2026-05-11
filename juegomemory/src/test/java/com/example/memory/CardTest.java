package com.example.memory;

import org.example.Card;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    private Card card;

    // la carta tiene que estar boca abajo al crearse
    @Test
    void cartaInicialmenteBocaAbajo() {
        try {
            card = new Card("🍎");
            boolean faceUp = card.isFaceUp();
            assertFalse(faceUp);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // la carta no debe estar emparejada al principio
    @Test
    void cartaInicialmenteNoEmparejada() {
        try {
            card = new Card("🍎");
            boolean matched = card.isMatched();
            assertFalse(matched);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // al hacer flip la carta debe quedar boca arriba
    @Test
    void flipCartaBocaArriba() {
        try {
            card = new Card("🍎");
            card.flip();
            boolean faceUp = card.isFaceUp();
            assertTrue(faceUp);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // si hacemos flip dos veces vuelve a estar boca abajo
    @Test
    void flipDosVecesVuelveABocaAbajo() {
        try {
            card = new Card("🍎");
            card.flip();
            card.flip();
            boolean faceUp = card.isFaceUp();
            assertFalse(faceUp);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // setMatched debe marcar la carta como emparejada
    @Test
    void setMatchedMarcaComoEmparejada() {
        try {
            card = new Card("🍎");
            card.setMatched();
            boolean matched = card.isMatched();
            assertTrue(matched);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // cuando esta emparejada tambien debe quedar visible
    @Test
    void setMatchedVisible() {
        try {
            card = new Card("🍎");
            card.setMatched();
            boolean faceUp = card.isFaceUp();
            assertTrue(faceUp);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }

    // comprobamos que el simbolo es el que pusimos
    @Test
    void getSymbol() {
        try {
            card = new Card("🍎");
            String symbol = card.getSymbol();
            assertEquals("🍎", symbol);
        } catch (Exception e) {
            fail("No deberia lanzar excepcion: " + e.getMessage());
        }
    }
}
