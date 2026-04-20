package model;

public class Tarefa {
    private String titulo;
    private String descricao;
    private boolean status;

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = false;
    }

    public void marcarConcluida() {
        this.status = true;
    }

    public void mostrarTarefa() {

        if (status) {
            System.out.println("[X] " + titulo + " - " + descricao);
        } else {
            System.out.println("[ ] " + titulo + " - " + descricao);
        }
    }
}

