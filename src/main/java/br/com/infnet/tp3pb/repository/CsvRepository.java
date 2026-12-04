package br.com.infnet.tp3pb.repository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.LongFunction;

public abstract class CsvRepository<T> {
    private static final char separador = ';';

    private final Path arquivo;
    private final String cabecalho;

    protected CsvRepository(Path arquivo, String cabecalho) {
        this.arquivo = arquivo;
        this.cabecalho = cabecalho;
    }

    protected abstract Long id(T item);

    protected abstract String[] entradas(T item);

    protected abstract T deCampos(String[] campos);


    public List<T> listar() {
        List<T> itens = new ArrayList<>();
        if (!Files.exists(arquivo)) return itens;
        int colunas = cabecalho.split(String.valueOf(separador)).length;
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            for (int i = 1; i < linhas.size(); i++) {
                if (linhas.get(i).isBlank()) continue;
                String[] campos = linhas.get(i).split(String.valueOf(separador), -1);
                if (campos.length != colunas) {
                    throw new IllegalStateException(arquivo + ", linha " + (i + 1)
                            + ": esperados " + colunas + " campos, encontrados " + campos.length);
                }
                itens.add(deCampos(campos));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler " + arquivo, e);
        }
        return itens;
    }


    public Optional<T> buscarPorId(Long id) {
        for (T item : listar()){
            if(id(item).equals(id)){
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }


    public T adicionar(LongFunction<T> adicionado) {
        List<T> itens = listar();
        long id = 0L;
        for (T item : itens){
            long atual = id(item);
            if (atual > id){
                id = atual;
            }
        }
        long novoId = id + 1;
        T novo = adicionado.apply(novoId);
        itens.add(novo);
        salvarTodos(itens);
        return novo;
    }

    public void atualizar(T atualizado) {
        List<T> itens = listar();
        for (int i = 0; i < itens.size(); i++) {
            if (id(itens.get(i)).equals(id(atualizado))) {
                itens.set(i, atualizado);
                salvarTodos(itens);
                return;
            }
        }
    }

    public boolean remover(long id) {
        List<T> itens = listar();
        boolean removeu = itens.removeIf(i -> id(i) == id);
        if (removeu) salvarTodos(itens);
        return removeu;
    }

    private void salvarTodos(List<T> itens) {
        List<String> linhas = new ArrayList<>();
        linhas.add(cabecalho);
        for (T item : itens) {
            List<String> valoresLinha = new ArrayList<>();
            for (String campo : entradas(item)){
                valoresLinha.add(escapar(campo));
            }
            linhas.add(String.join(";", valoresLinha));
        }
        try {
            Files.write(arquivo, linhas);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao gravar " + arquivo, e);
        }
    }

    private String escapar(String valor) {
        if (valor == null) return "";
        return valor.replace("\r", " ").replace("\n", " ");
    }

}
