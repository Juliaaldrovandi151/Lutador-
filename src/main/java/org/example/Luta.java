package org.example;

import java.util.Random;

public class Luta {
    //ATRIBUTOS
    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;

    //PERSONALIZADOS

    public void marcarLuta(Lutador l2, Lutador l3){
        if (l2.getCategoria().equals(l3.getCategoria())&& l2 != l3){
            this.aprovada = true;
            this.desafiado = l2;
            this.desafiante = l3;
        } else {
            this.aprovada = false;
            this.desafiado = null;
            this.desafiante = null;
        }
    }
    public void Lutar(){
        if(this.aprovada){
            System.out.println("--- DESAFIADO --- \n");
            this.getDesafiado().apresentar();
            System.out.println("--- DESAFIANTES ---\n");
            this.getDesafiante().apresentar();

            Random aleatorio = new Random();
            int vencedor = aleatorio.nextInt(3);
            switch(vencedor){
                case 0: //EMPATE
                    System.out.println("EMPATOU!");
                    this.desafiado.empatar();
                    this.desafiante.empatar();
                    break;
                case 1: // DESAFIADO GANHOU
                    System.out.println("VITORIA: " + this.desafiado.getNome());
                    this.desafiado.ganharLuta();
                    this.desafiante.perderLuta();
                    break;
                case 2: // DESAFIANTE GANHOU
                    System.out.println("VITORIA: " + this.desafiante.getNome());
                    this.desafiado.perderLuta();
                    this.desafiante.ganharLuta();
                    break;
            }
        }else{
            System.out.println("A LUTA NÃO PODE ACONTECER!");
        }
    }
    // CONSTRUTOR
/*
    public Luta(Lutador desafiado, Lutador desafiante, int rounds, boolean aprovada) {
        this.desafiado = desafiado;
        this.desafiante = desafiante;
        this.rounds = rounds;
        this.aprovada = aprovada;
    }

 */


    // ESPECIAIS

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public int getRounds() {
        return rounds;
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }
}
