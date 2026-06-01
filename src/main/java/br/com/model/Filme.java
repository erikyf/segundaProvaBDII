package br.com.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Filme {
    private String id;
    private String titulo;
    private String diretor;
    private String genero;
    private Integer anoLancamento;
    private Integer duracaoMinutos;
    private Double avaliacao;
    private StatusFilme status;

    public Filme(Object o, String s, String s1, String s2, int i, int i1, Double d, StatusFilme statusFilme) {
        this.id = o.toString();
        this.titulo = s;
        this.diretor = s1;
        this.genero = s2;
        this.anoLancamento = i;
        this.duracaoMinutos = i1;
        this.avaliacao = d;
        this.status = StatusFilme.DISPONIVEL;
    }
}
