package spring.architecture.core.domain.repository;

import spring.architecture.core.domain.entity.Pessoa;

public interface GeraPessoaRepository {
    Pessoa salvar(Pessoa geraPessoa);
}
