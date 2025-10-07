package br.com.medtech.msagendamento.core.util;

import java.util.UUID;

public final class Generator {

    public static UUID generateId() {
        return UUID.randomUUID();
    }

}
