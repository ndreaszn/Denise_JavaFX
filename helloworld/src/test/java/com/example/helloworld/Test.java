package com.example.helloworld;

import org.example.Model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

class HelloWorldTest {

    private Model model;

    @Test
    void testMensajeInicial() {
        try {
            Model model = new Model();
            String mensaje = model.getMessage();
            assertEquals("Hello World", mensaje);
        } catch (Exception e) {
            System.out.println("No deberia lanzar excepcion: " + e.getMessage());
        }
    }
}


