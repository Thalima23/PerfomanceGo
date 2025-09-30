package salao.repository;

import salao.model.Servico;

public interface ServicoRepository {
    
    // CRUD DO SALÃO
    
    void criarServico(Servico servico);          // C = Create
    void listarTodos();                           // R = Read (listar todos)
    void consultarPorId(int id);                 // R = Read (consultar específico)
    void atualizarServico(Servico servico);      // U = Update
    void deletarServico(int id);                 // D = Delete
}