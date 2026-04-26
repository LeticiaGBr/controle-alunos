package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import database.ConexaoMongo;
import model.Aluno;
import org.bson.Document;

import java.util.Arrays;
import java.util.List;

public class AlunoDAO {

    private MongoCollection<Document> collection;

    public AlunoDAO() {
        MongoDatabase db = ConexaoMongo.conectar();
        collection = db.getCollection("alunos");
    }

    // INSERT
    public void inserirAluno(Aluno aluno) {

        Document disciplinas = new Document("Banco de Dados", aluno.getBancoDeDados())
                .append("Programacao", aluno.getProgramacao());

        Document doc = new Document("nome", aluno.getNome())
                .append("matricula", aluno.getMatricula())
                .append("turma", aluno.getTurma())
                .append("disciplinas", disciplinas);

        collection.insertOne(doc);
        System.out.println("Aluno inserido!");
    }

    // FIND
    public void buscarPorTurma(String turma) {
    	collection.find(Filters.eq("turma", turma))
        .forEach(doc -> {
            Document disciplinas = (Document) doc.get("disciplinas");

            Number bdNum = (Number) disciplinas.get("Banco de Dados");
            Number progNum = (Number) disciplinas.get("Programacao");

            double bd = bdNum.doubleValue();
            double prog = progNum.doubleValue();

            System.out.println("Nome: " + doc.getString("nome"));
            System.out.println("Matrícula: " + doc.getString("matricula"));
            System.out.println("BD: " + bd);
            System.out.println("Programacao: " + prog);
            System.out.println("-------------------------");
        });
    }

    // UPDATE
    public void atualizarNota(String matricula, String disciplina, double novaNota) {
        collection.updateOne(
                Filters.eq("matricula", matricula),
                Updates.set("disciplinas." + disciplina, novaNota)
        );
        System.out.println("Nota atualizada!");
    }

    // DELETE
    public void removerAluno(String matricula) {
        collection.deleteOne(Filters.eq("matricula", matricula));
        System.out.println("Aluno removido!");
    }

    // REPLACE
    public void substituirAluno(String matricula, Aluno novoAluno) {

        Document disciplinas = new Document("Banco de Dados", novoAluno.getBancoDeDados())
                .append("Programacao", novoAluno.getProgramacao());

        Document doc = new Document("nome", novoAluno.getNome())
                .append("matricula", novoAluno.getMatricula())
                .append("turma", novoAluno.getTurma())
                .append("disciplinas", disciplinas);

        collection.replaceOne(Filters.eq("matricula", matricula), doc);

        System.out.println("Aluno substituído!");
    }

    // AGGREGATE
    public void calcularMedia() {

        List<Document> pipeline = Arrays.asList(
                new Document("$group", new Document("_id", null)
                        .append("mediaBD", new Document("$avg", "$disciplinas.Banco de Dados"))
                        .append("mediaProg", new Document("$avg", "$disciplinas.Programacao"))
                )
        );

        collection.aggregate(pipeline).forEach(doc -> {
        	double bd = ((Number) doc.get("mediaBD")).doubleValue();
        	double prog = ((Number) doc.get("mediaProg")).doubleValue();

        	System.out.printf("Média Banco de Dados: %.2f\n", bd);
        	System.out.printf("Média Programacao: %.2f\n", prog);
        });
    }
}