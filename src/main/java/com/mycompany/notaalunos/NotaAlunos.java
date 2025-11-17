/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.notaalunos;

import javax.swing.JOptionPane;
/**
 *
 * @author fatec-dsm2
 */
public class NotaAlunos {

    public static void main(String[] args) {
        // 1) Pergunta o nome
        String nome = JOptionPane.showInputDialog(null, "Qaul o nome completo do aluno:", "Cadastro", JOptionPane.QUESTION_MESSAGE);
        if (nome == null || nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Operação cancelada ou nome vazio. Encerrando.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Aluno est = new Aluno(nome);

        // 2) Pede as três notas (com validação)
        String[] provas = {"Primeira Nota", "Segunda Nota", "Terceira Nota"};
        double[] nota = new double[3];

        for (int i = 0; i < 3; i++) {
            boolean ok = false;
            while (!ok) {
                String entrada = JOptionPane.showInputDialog(null, "Digite a nota de " + provas[i] + " (0.0 - 10.0):", "Lançamento de Notas", JOptionPane.QUESTION_MESSAGE);
                if (entrada == null) { // usuário cancelou
                    JOptionPane.showMessageDialog(null, "Entrada cancelada. Não foi possível concluir.", "Cancelado", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                entrada = entrada.trim();
                if (entrada.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Campo vazio. Por favor , tente um valor válido.", "Erro", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                try {
                    double valor = Double.parseDouble(entrada);
                    if (valor < 0.0 || valor > 10.0) {
                        JOptionPane.showMessageDialog(null, "Nota fora do intervalo (0.0 - 10.0).", "Erro", JOptionPane.ERROR_MESSAGE);
                        continue;
                    }
                    nota[i] = valor;
                    ok = true;
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null, "Formato inválido. Use números (ex: 7.5).", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // 3) Registra notas e calcula média
        est.registroNotas(nota);
        double media = est.calcularMediaAritmetica();
        String situacao = est.obterSituacao();

        // 4) Mostra resultado (formatação diferente do amigo)
        String msg = new StringBuilder()
                .append("== Resultado da Avaliação ==\n")
                .append("Aluno: ").append(est.getNome()).append("\n\n")
                .append(String.format("Notas registradas:\n - TP1: %.2f\n - TP2: %.2f\n - TP3: %.2f\n\n",nota[0],nota[1],nota[2]))
                .append(String.format("Média geral: %.2f\n", media))
                .append("Status final: ").append(situacao)
                .toString();

        JOptionPane.showMessageDialog(null, msg, "Resultado", JOptionPane.INFORMATION_MESSAGE);
    }
}
