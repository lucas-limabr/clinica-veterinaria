package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTutorTest {

    BuilderTutor builderTutor;
    Tutor tutor;

    @BeforeEach
    void setUp() {
        builderTutor = new BuilderTutor();
    }

    @Test
    void deveCriarTutor() {
        tutor = builderTutor.setNome("Nicolas")
                .setCpf("12345678900")
                .setDataNascimento(LocalDate.of(2002, 06, 02))
                .build();
        assertNotNull(tutor);
    }

    @Test
    void deveLancarExcecaoQuandoCpfNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            tutor = builderTutor.setNome("Nicolas")
                    .setDataNascimento(LocalDate.of(2002, 06, 02))
                    .build();
        });

        assertEquals("O campo cpf é obrigatório", e.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoNomeNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            tutor = builderTutor.setCpf("123456")
                    .setDataNascimento(LocalDate.of(2002, 06, 02))
                    .build();
        });

        assertEquals("O campo nome é obrigatório", e.getMessage());
    }
}