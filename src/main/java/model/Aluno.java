package model;

public class Aluno {

    private String nome;
    private String matricula;
    private String turma;
    private double bancoDeDados;
    private double programacao;

    public Aluno(String nome, String matricula, String turma,
                 double bancoDeDados, double programacao) {
        this.nome = nome;
        this.matricula = matricula;
        this.turma = turma;
        this.bancoDeDados = bancoDeDados;
        this.programacao = programacao;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public String getTurma() { return turma; }
    public double getBancoDeDados() { return bancoDeDados; }
    public double getProgramacao() { return programacao; }
}