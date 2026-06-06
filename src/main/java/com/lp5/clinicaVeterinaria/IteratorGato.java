package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class IteratorGato implements Iterator<Animal>{

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Animal next() {
        return null;
    }
}
