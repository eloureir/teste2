package com.teste2;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class NotasTest {

    @Test
    public void testeCalcularMediaCorreto(){
       calcularMedia NotaCorreta = new calcularMedia();

        assertAll(-2, NotaCorreta.calcularMedia(-2, -2, -2));
        assertEquals(20, NotaCorreta.calcularMedia(20, 20, 20));
    }
    
}
