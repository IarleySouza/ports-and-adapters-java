package spring.architecture.core.usecase;

import spring.architecture.core.domain.entity.Pessoa;
import spring.architecture.core.domain.repository.GeraPessoaRepository;

public class ComandoGeraPessoaUseCase {
    private final GeraPessoaRepository geraPessoaRepository;

    public ComandoGeraPessoaUseCase(GeraPessoaRepository geraPessoaRepository) {
        this.geraPessoaRepository = geraPessoaRepository;
    }

    public Pessoa salvar(Pessoa geraPessoa) {
        return geraPessoaRepository.salvar(geraPessoa);
    }
}
