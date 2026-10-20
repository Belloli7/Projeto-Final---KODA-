package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/** Camada de servico do catalogo, preparada para regras futuras. */
@Service
public class JogoService {
    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public List<Jogo> listar() {
        return repository.listarAtivos();
    }

    public Optional<Jogo> buscarPorId(long id) {
        return repository.buscarAtivoPorId(id);
    }
}
