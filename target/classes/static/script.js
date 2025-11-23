document.getElementById('cadastroForm').addEventListener('submit', async (event) => {
    event.preventDefault();

    const form = event.target;
    const formData = new FormData(form);
    const data = Object.fromEntries(formData.entries());

    // Validações básicas
    if (!validarCPF(data.cpf)) {
        showMessage('CPF inválido! Use o formato: 000.000.000-00', 'red');
        return;
    }

    if (!validarTelefone(data.telefone)) {
        showMessage('Telefone inválido! Use o formato: (00) 00000-0000', 'red');
        return;
    }

    if (!validarEstado(data.estado)) {
        showMessage('Estado inválido! Use 2 letras (ex: SP, RJ, MG)', 'red');
        return;
    }

    const messageDiv = document.getElementById('message');
    const submitButton = form.querySelector('button[type="submit"]');
    const originalButtonText = submitButton.textContent;
    
    // Mostrar loading
    submitButton.disabled = true;
    submitButton.textContent = 'Cadastrando...';
    messageDiv.textContent = 'Cadastrando...';
    messageDiv.style.color = 'blue';

    try {
        const response = await fetch('/cadastrar', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        const result = await response.text();

        if (response.ok) {
            showMessage(result, 'green');
            form.reset();
            submitButton.textContent = 'Cadastrado!';
            setTimeout(() => {
                submitButton.textContent = originalButtonText;
                // Redirecionar para login após cadastro
                redirecionarParaLogin();
            }, 2000);
        } else {
            showMessage('Erro ao cadastrar: ' + result, 'red');
            submitButton.textContent = originalButtonText;
        }
    } catch (error) {
        showMessage('Erro de conexão: ' + error.message, 'red');
        submitButton.textContent = originalButtonText;
    } finally {
        submitButton.disabled = false;
    }
});

// Funções de validação (simplificadas)
function validarCPF(cpf) {
    const cpfRegex = /^\d{3}\.\d{3}\.\d{3}-\d{2}$/;
    return cpfRegex.test(cpf);
}

function validarTelefone(telefone) {
    const telefoneRegex = /^\(\d{2}\) \d{4,5}-\d{4}$/;
    return telefoneRegex.test(telefone);
}

function validarEstado(estado) {
    const estadoRegex = /^[A-Za-z]{2}$/;
    return estadoRegex.test(estado);
}

// Função para mostrar mensagens
function showMessage(message, color) {
    const messageDiv = document.getElementById('message');
    messageDiv.textContent = message;
    messageDiv.style.color = color;
}

// Função para redirecionar para login após cadastro bem-sucedido
function redirecionarParaLogin() {
    setTimeout(() => {
        window.location.href = 'login.html';
    }, 2000);
}

// Máscaras básicas (opcionais - podem ser removidas se quiser mais simples)
document.addEventListener('DOMContentLoaded', function() {
    const cpfInput = document.getElementById('cpf');
    const telefoneInput = document.getElementById('telefone');
    const estadoInput = document.getElementById('estado');

    // Máscara para CPF
    cpfInput.addEventListener('input', function(e) {
        let value = e.target.value.replace(/\D/g, '');
        if (value.length > 11) value = value.substring(0, 11);
        
        if (value.length > 9) {
            value = value.replace(/(\d{3})(\d{3})(\d{3})(\d{2})/, '$1.$2.$3-$4');
        } else if (value.length > 6) {
            value = value.replace(/(\d{3})(\d{3})(\d{1,3})/, '$1.$2.$3');
        } else if (value.length > 3) {
            value = value.replace(/(\d{3})(\d{1,3})/, '$1.$2');
        }
        e.target.value = value;
    });

    // Máscara para Telefone
    telefoneInput.addEventListener('input', function(e) {
        let value = e.target.value.replace(/\D/g, '');
        if (value.length > 11) value = value.substring(0, 11);
        
        if (value.length === 11) {
            value = value.replace(/(\d{2})(\d{5})(\d{4})/, '($1) $2-$3');
        } else if (value.length === 10) {
            value = value.replace(/(\d{2})(\d{4})(\d{4})/, '($1) $2-$3');
        } else if (value.length > 6) {
            value = value.replace(/(\d{2})(\d{0,5})/, '($1) $2');
        } else if (value.length > 2) {
            value = value.replace(/(\d{2})(\d{0,4})/, '($1) $2');
        } else if (value.length > 0) {
            value = value.replace(/(\d{0,2})/, '($1');
        }
        e.target.value = value;
    });

    // Máscara para Estado (maiúsculas)
    estadoInput.addEventListener('input', function(e) {
        let value = e.target.value.toUpperCase().replace(/[^A-Za-z]/g, '');
        if (value.length > 2) value = value.substring(0, 2);
        e.target.value = value;
    });
});