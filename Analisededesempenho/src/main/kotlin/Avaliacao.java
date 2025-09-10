import java.util.*;
import java.util.stream.*;

class Avaliacao {
    String nomeFuncionario;
    double nota;
    String departamento;

    public Avaliacao(String nomeFuncionario, double nota, String departamento) {
        this.nomeFuncionario = nomeFuncionario;
        this.nota = nota;
        this.departamento = departamento.toLowerCase();
    }

    @Override
    public String toString() {
        return nomeFuncionario + " (" + departamento + " - " + nota + ")";
    }
}