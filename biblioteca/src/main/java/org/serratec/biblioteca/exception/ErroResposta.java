package org.serratec.biblioteca.exception;

import java.time.LocalDateTime;

public class ErroResposta {

    private LocalDateTime dataHora;
    private String mensagem;

    public ErroResposta(LocalDateTime dataHora, String mensagem) {
        this.dataHora = dataHora;
        this.mensagem = mensagem;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getMensagem() {
        return mensagem;
    }
}
