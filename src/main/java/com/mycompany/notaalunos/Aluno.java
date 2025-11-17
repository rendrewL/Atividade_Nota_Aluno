/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.notaalunos;

import java.util.Arrays;

/**
 *
 * @author fatec-dsm2
 */
public class Aluno {
       private String nome;
       
    private double[] notas;
    
    private double media;

    public Aluno(String nome) {
        this.nome = (nome == null) ? "" : nome.trim();
        
        
        this.notas = new double[3];
        
        this.media = Double.NaN;
    }

    public String getNome() {
        return nome;
    }

    // Registra as notas recebidas em um array (espera exatamente 3 elementos)
    public void registroNotas(double[] Notasnew) {
        if (Notasnew == null || Notasnew.length != 3) {
            throw new IllegalArgumentException("Precisam ser fornecidas exatamente 3 notas.");
        }
        System.arraycopy(Notasnew, 0, this.notas, 0, 3);
    }

    public double calcularMediaAritmetica() {
        double soma = 0.0;
        for (double n : notas) soma += n;
        this.media = soma / notas.length;
        return this.media;
    }

    public double getMedia() {
        return media;
    }
    public String obterSituacao() {
        if (Double.isNaN(media)) {
            throw new IllegalStateException("Média não está sendo calculada corretamente, tente novamente.");
        }
        if (media < 6.0) return "Reprovado";
        if (media <= 9.0) return "Aprovado";
        return "Ótimo Aproveitamento";
    }
    public double[] getNotas() {
        return Arrays.copyOf(notas, notas.length);
    }

    @Override
    public String toString() {
        return String.format("Aluno: %s\nTP1: %.2f | TP2: %.2f | TP3: %.2f\nMédia: %.2f\nSituação: %s",
                nome,
                notas[0], notas[1], notas[2],
                media,
                (Double.isNaN(media) ? "Média não calculada" : obterSituacao()));
    }
}
