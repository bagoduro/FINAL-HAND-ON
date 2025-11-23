document.addEventListener('DOMContentLoaded', async function() {
    const usuarioSelect = document.getElementById('usuarioId');
    const loggedInUserId = sessionStorage.getItem('loggedInUserId');

    // Redirecionar para o login se não houver usuário logado
    if (!loggedInUserId) {
        alert('Você precisa estar logado para cadastrar produtos.');
        window.location.href = '/login.html';
        return;
    }

    // Carregar usuários para o dropdown
    async function loadUsuarios() {
        try {
            const response = await fetch('/usuarios'); // Endpoint para listar usuários
            if (response.ok) {
                const usuarios = await response.json();
                usuarioSelect.innerHTML = '';
                usuarios.forEach(usuario => {
                    const option = document.createElement('option');
                    option.value = usuario.id;
                    option.textContent = usuario.nome; // Supondo que o Usuario tenha um campo 'nome'
                    usuarioSelect.appendChild(option);
                });

                // Pre-selecionar o usuário logado
                if (loggedInUserId) {
                    usuarioSelect.value = loggedInUserId;
                }

            } else {
                console.error('Erro ao carregar usuários:', response.statusText);
            }
        } catch (error) {
            console.error('Erro ao conectar para carregar usuários:', error);
        }
    }

    loadUsuarios();

    document.getElementById('cadastroProdutoForm').addEventListener('submit', async function(event) {
        event.preventDefault();

        const formData = new FormData(this);
        const data = {};
        formData.forEach((value, key) => (data[key] = value));

        // Convertendo a validade para o formato ISO (YYYY-MM-DD) se existir
        if (data.validade) {
            data.validade = new Date(data.validade).toISOString().split('T')[0];
        }
        data.quantidade = parseInt(data.quantidade, 10);
        data.usuarioId = parseInt(data.usuarioId, 10); // Adiciona esta linha para garantir que usuarioId seja um número

        try {
            const response = await fetch('/produtos', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(data)
            });

            const result = await response.text();
            document.getElementById('message').textContent = result;
            if (response.ok) {
                document.getElementById('message').style.color = 'green';
                this.reset(); // Limpa o formulário em caso de sucesso
            } else {
                document.getElementById('message').style.color = 'red';
            }

        } catch (error) {
            console.error('Erro:', error);
            document.getElementById('message').textContent = 'Erro ao conectar com o servidor.';
            document.getElementById('message').style.color = 'red';
        }
    });
});
