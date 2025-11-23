package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import exceptions.ValidacaoException;
import model.Produto;
import repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto cadastrarProduto(Produto produto) {
        // Adicione validações aqui, se necessário
        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new ValidacaoException("O nome do produto é obrigatório.");
        }
        if (produto.getQuantidade() <= 0) {
            throw new ValidacaoException("A quantidade deve ser maior que zero.");
        }
        // Outras validações, como validade, lote, etc.

        return produtoRepository.salvar(produto);
    }

    public Produto atualizarProduto(Produto produto, Long loggedInUserId) {
        if (produto.getId() == null) {
            throw new ValidacaoException("ID do produto é obrigatório para atualização.");
        }
        
        // Verificar se o produto pertence ao usuário logado
        Produto produtoExistente = produtoRepository.buscarPorId(produto.getId());
        if (produtoExistente == null || produtoExistente.getUsuarioId() == null || !produtoExistente.getUsuarioId().equals(loggedInUserId)) {
            throw new ValidacaoException("Você não tem permissão para editar este produto.");
        }

        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new ValidacaoException("O nome do produto é obrigatório.");
        }
        if (produto.getQuantidade() <= 0) {
            throw new ValidacaoException("A quantidade deve ser maior que zero.");
        }
        // Outras validações

        return produtoRepository.atualizar(produto);
    }

    public void deletarProduto(Long id, Long loggedInUserId) {
        if (id == null) {
            throw new ValidacaoException("ID do produto é obrigatório para exclusão.");
        }

        // Verificar se o produto pertence ao usuário logado
        Produto produtoExistente = produtoRepository.buscarPorId(id);
        if (produtoExistente == null || produtoExistente.getUsuarioId() == null || !produtoExistente.getUsuarioId().equals(loggedInUserId)) {
            throw new ValidacaoException("Você não tem permissão para deletar este produto.");
        }

        produtoRepository.deletar(id);
    }

    public Produto buscarProdutoPorId(Long id) {
        if (id == null) {
            throw new ValidacaoException("ID do produto é obrigatório para busca.");
        }
        return produtoRepository.buscarPorId(id);
    }

    public List<Produto> listarTodosProdutos() {
        return produtoRepository.listarTodos();
    }

    public List<Produto> listarProdutosPorUsuario(Long usuarioId) {
        if (usuarioId == null) {
            throw new ValidacaoException("ID do usuário é obrigatório para listar produtos.");
        }
        return produtoRepository.listarPorUsuario(usuarioId);
    }
}
