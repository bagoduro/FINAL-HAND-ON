// Variáveis globais para controle de edição
let produtoEditando = null;
let dadosOriginais = null;

document.addEventListener('DOMContentLoaded', async function() {
    const estoqueTableBody = document.getElementById('estoqueTableBody');
    const messageElement = document.getElementById('message');
    const filterUsuarioSelect = document.getElementById('filterUsuario');
    const editingInfo = document.getElementById('editingInfo');
    const totalProdutosElement = document.getElementById('totalProdutos');
    const totalUsuariosElement = document.getElementById('totalUsuarios');
    const quantidadeTotalElement = document.getElementById('quantidadeTotal');

    let allProdutos = []; // Para armazenar todos os produtos e permitir filtragem local
    let allUsuarios = []; // Para armazenar todos os usuários para exibição
    const loggedInUserId = sessionStorage.getItem('loggedInUserId'); // Obter o ID do usuário logado

    // Redirecionar para o login se não houver usuário logado
    if (!loggedInUserId) {
        alert('Você precisa estar logado para visualizar o estoque.');
        window.location.href = '/login.html';
        return;
    }

    // Função para carregar usuários para o filtro
    async function loadUsuariosForFilter() {
        try {
            const response = await fetch('/usuarios');
            if (response.ok) {
                allUsuarios = await response.json();
                filterUsuarioSelect.innerHTML = '<option value="">Todos os Usuários</option>';
                allUsuarios.forEach(usuario => {
                    const option = document.createElement('option');
                    option.value = usuario.id;
                    option.textContent = usuario.nome;
                    filterUsuarioSelect.appendChild(option);
                });
                
                // Atualizar estatística de usuários
                totalUsuariosElement.textContent = allUsuarios.length;
            } else {
                console.error('Erro ao carregar usuários para filtro:', response.statusText);
            }
        } catch (error) {
            console.error('Erro ao conectar para carregar usuários para filtro:', error);
        }
    }

    // Função para buscar produtos e exibir na tabela
    async function loadProdutos(usuarioId = null) {
        messageElement.textContent = '';
        try {
            const url = usuarioId ? `/produtos/usuario/${usuarioId}` : '/produtos';
            const response = await fetch(url);

            if (response.ok) {
                allProdutos = await response.json();
                renderTable(allProdutos);
                updateStatistics(allProdutos);
            } else {
                messageElement.textContent = `Erro ao carregar produtos: ${response.statusText}`;
                estoqueTableBody.innerHTML = '';
            }
        } catch (error) {
            console.error('Erro ao conectar para carregar produtos:', error);
            messageElement.textContent = 'Erro ao conectar com o servidor para carregar produtos.';
            estoqueTableBody.innerHTML = '';
        }
    }

    // Função para atualizar estatísticas
    function updateStatistics(produtos) {
        totalProdutosElement.textContent = produtos.length;
        
        const quantidadeTotal = produtos.reduce((total, produto) => {
            return total + (produto.quantidade || 0);
        }, 0);
        quantidadeTotalElement.textContent = quantidadeTotal;
    }

    // Função para renderizar a tabela com base nos produtos fornecidos
    function renderTable(produtosToRender) {
        estoqueTableBody.innerHTML = '';
        if (produtosToRender.length === 0) {
            estoqueTableBody.innerHTML = '<tr><td colspan="8" class="text-center">Nenhum produto encontrado.</td></tr>';
            document.getElementById('emptyState').classList.remove('d-none');
            return;
        }
        
        document.getElementById('emptyState').classList.add('d-none');

        produtosToRender.forEach(produto => {
            const row = estoqueTableBody.insertRow();
            const loggedInUserIdNum = parseInt(loggedInUserId, 10);
            const produtoUsuarioIdNum = parseInt(produto.usuarioId, 10);
            const podeEditar = loggedInUserIdNum === produtoUsuarioIdNum;

            // ID (não editável)
            row.insertCell(0).textContent = produto.id;

            // Nome (editável)
            const nomeCell = row.insertCell(1);
            if (produtoEditando && produtoEditando.id === produto.id) {
                nomeCell.innerHTML = `<input type="text" class="form-control-inline" value="${produto.nome}" data-field="nome">`;
            } else {
                nomeCell.textContent = produto.nome;
            }

            // Validade (editável)
            const validadeCell = row.insertCell(2);
            if (produtoEditando && produtoEditando.id === produto.id) {
                const dataValidade = produto.validade || '';
                validadeCell.innerHTML = `<input type="date" class="form-control-inline" value="${dataValidade}" data-field="validade">`;
            } else {
                validadeCell.textContent = produto.validade || 'N/A';
            }

            // Quantidade (editável)
            const quantidadeCell = row.insertCell(3);
            if (produtoEditando && produtoEditando.id === produto.id) {
                quantidadeCell.innerHTML = `<input type="number" class="form-control-inline" value="${produto.quantidade}" min="1" data-field="quantidade">`;
            } else {
                quantidadeCell.innerHTML = `<span class="badge-quantidade">${produto.quantidade}</span>`;
            }

            // Lote (editável)
            const loteCell = row.insertCell(4);
            if (produtoEditando && produtoEditando.id === produto.id) {
                loteCell.innerHTML = `<input type="text" class="form-control-inline" value="${produto.lote || ''}" data-field="lote">`;
            } else {
                loteCell.textContent = produto.lote || 'N/A';
            }

            // Tipo (editável)
            const tipoCell = row.insertCell(5);
            if (produtoEditando && produtoEditando.id === produto.id) {
                tipoCell.innerHTML = `<input type="text" class="form-control-inline" value="${produto.tipo || ''}" data-field="tipo">`;
            } else {
                if (produto.tipo) {
                    tipoCell.innerHTML = `<span class="badge-tipo">${produto.tipo}</span>`;
                } else {
                    tipoCell.textContent = 'N/A';
                }
            }

            // Usuário (não editável)
            const usuarioCell = row.insertCell(6);
            const usuario = allUsuarios.find(u => u.id === produto.usuarioId);
            usuarioCell.textContent = usuario ? usuario.nome : 'Desconhecido';

            // Ações
            const acoesCell = row.insertCell(7);
            acoesCell.style.whiteSpace = 'nowrap';

            if (produtoEditando && produtoEditando.id === produto.id) {
                // Botões durante edição
                const saveButton = document.createElement('button');
                saveButton.innerHTML = '<i class="bi bi-check-lg"></i>';
                saveButton.classList.add('btn', 'btn-save', 'btn-action');
                saveButton.title = 'Salvar alterações';
                saveButton.addEventListener('click', () => salvarEdicaoInline(produto.id, row));
                acoesCell.appendChild(saveButton);

                const cancelButton = document.createElement('button');
                cancelButton.innerHTML = '<i class="bi bi-x-lg"></i>';
                cancelButton.classList.add('btn', 'btn-cancel', 'btn-action');
                cancelButton.title = 'Cancelar edição';
                cancelButton.addEventListener('click', cancelarEdicao);
                acoesCell.appendChild(cancelButton);
            } else {
                // Botões normais
                const editButton = document.createElement('button');
                editButton.innerHTML = '<i class="bi bi-pencil"></i>';
                editButton.classList.add('btn', 'btn-edit', 'btn-action');
                editButton.title = 'Editar produto';
                editButton.disabled = !podeEditar;
                editButton.addEventListener('click', () => iniciarEdicao(produto, row));
                acoesCell.appendChild(editButton);

                const deleteButton = document.createElement('button');
                deleteButton.innerHTML = '<i class="bi bi-trash"></i>';
                deleteButton.classList.add('btn', 'btn-delete', 'btn-action');
                deleteButton.title = 'Excluir produto';
                deleteButton.disabled = !podeEditar;
                deleteButton.addEventListener('click', () => deleteProduto(produto.id));
                acoesCell.appendChild(deleteButton);

                if (!podeEditar) {
                    editButton.title = 'Você só pode editar produtos que cadastrou';
                    deleteButton.title = 'Você só pode excluir produtos que cadastrou';
                }
            }

            // Adicionar classe de edição se estiver editando
            if (produtoEditando && produtoEditando.id === produto.id) {
                row.classList.add('editing');
            }
        });
    }

    // Função para iniciar edição
    function iniciarEdicao(produto, row) {
        produtoEditando = { ...produto };
        dadosOriginais = { ...produto };
        
        // Mostrar aviso de edição
        editingInfo.style.display = 'block';
        
        // Recarregar a tabela para mostrar campos de edição
        loadProdutos(filterUsuarioSelect.value);
    }

    // Função para salvar edição inline
    async function salvarEdicaoInline(produtoId, row) {
        const inputs = row.querySelectorAll('input[data-field]');
        const dadosAtualizados = { ...produtoEditando };

        // Coletar dados dos inputs
        inputs.forEach(input => {
            const field = input.getAttribute('data-field');
            let value = input.value.trim();
            
            // Converter tipos específicos
            if (field === 'quantidade') {
                value = parseInt(value, 10);
                if (isNaN(value) || value < 1) {
                    showMessage('Quantidade deve ser um número maior que 0!', 'danger');
                    return;
                }
            } else if (field === 'validade' && value === '') {
                value = null;
            } else if ((field === 'lote' || field === 'tipo') && value === '') {
                value = null;
            }
            
            dadosAtualizados[field] = value;
        });

        try {
            const response = await fetch(`/produtos/${produtoId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                    'X-User-Id': loggedInUserId
                },
                body: JSON.stringify(dadosAtualizados)
            });

            if (response.ok) {
                // Limpar estado de edição
                produtoEditando = null;
                dadosOriginais = null;
                editingInfo.style.display = 'none';
                
                // Recarregar dados
                loadProdutos(filterUsuarioSelect.value);
                
                // Mostrar mensagem de sucesso
                showMessage('Produto atualizado com sucesso!', 'success');
            } else {
                const errorText = await response.text();
                showMessage(`Erro ao atualizar produto: ${errorText}`, 'danger');
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            showMessage('Erro de conexão com o servidor.', 'danger');
        }
    }

    // Função para cancelar edição
    function cancelarEdicao() {
        produtoEditando = null;
        dadosOriginais = null;
        editingInfo.style.display = 'none';
        loadProdutos(filterUsuarioSelect.value);
    }

    // Função para mostrar mensagens
    function showMessage(message, type) {
        messageElement.textContent = message;
        messageElement.className = `mt-4 text-center text-${type}`;
        setTimeout(() => {
            messageElement.textContent = '';
            messageElement.className = 'mt-4 text-center';
        }, 3000);
    }

    // Função para deletar um produto
    async function deleteProduto(id) {
        if (!confirm('Tem certeza que deseja deletar este produto?')) {
            return;
        }

        const loggedInUserId = sessionStorage.getItem('loggedInUserId');

        if (!loggedInUserId) {
            alert('Você precisa estar logado para editar/deletar produtos.');
            return;
        }

        // Verificar permissão também na deleção
        const produto = allProdutos.find(p => p.id === id);
        if (produto) {
            const loggedInUserIdNum = parseInt(loggedInUserId, 10);
            const produtoUsuarioIdNum = parseInt(produto.usuarioId, 10);
            
            if (loggedInUserIdNum !== produtoUsuarioIdNum) {
                showMessage('Você só pode deletar produtos que você cadastrou.', 'danger');
                return;
            }
        }

        try {
            const response = await fetch(`/produtos/${id}`, {
                method: 'DELETE',
                headers: {
                    'X-User-Id': loggedInUserId
                }
            });

            if (response.ok) {
                showMessage('Produto deletado com sucesso!', 'success');
                loadProdutos(filterUsuarioSelect.value);
            } else {
                const errorText = await response.text();
                showMessage(`Erro ao deletar produto: ${errorText}`, 'danger');
            }
        } catch (error) {
            console.error('Erro ao deletar produto:', error);
            showMessage('Erro ao conectar com o servidor para deletar produto.', 'danger');
        }
    }

    // Event Listener para o filtro de usuário
    filterUsuarioSelect.addEventListener('change', function() {
        const selectedUsuarioId = this.value;
        if (selectedUsuarioId === '') {
            loadProdutos(); // Carregar todos os produtos
        } else {
            loadProdutos(parseInt(selectedUsuarioId, 10)); // Carregar produtos do usuário selecionado
        }
    });

    // Carregar usuários para o filtro e, em seguida, os produtos ao iniciar a página
    loadUsuariosForFilter().then(() => {
        loadProdutos();
    });
});