document.getElementById('loginForm').addEventListener('submit', async function(event) {
    event.preventDefault();

    const form = event.target;
    const messageDiv = document.getElementById('message');
    const submitButton = form.querySelector('button[type="submit"]');
    const originalButtonText = submitButton.textContent;

    // Mostrar loading
    submitButton.disabled = true;
    submitButton.textContent = 'Entrando...';
    messageDiv.textContent = '';
    messageDiv.style.color = 'blue';

    const formData = new FormData(this);
    const data = {};
    formData.forEach((value, key) => (data[key] = value));

    try {
        const response = await fetch('/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        // Primeiro obtemos o texto da resposta
        const responseText = await response.text();
        
        // Tentamos fazer parse do JSON
        let result;
        try {
            result = JSON.parse(responseText);
        } catch (parseError) {
            // Se não for JSON válido, tratamos como texto simples
            console.log('Resposta não é JSON válido:', responseText);
            
            if (response.ok) {
                // Se a resposta foi bem-sucedida mas não é JSON, tentamos extrair dados manualmente
                messageDiv.style.color = 'green';
                messageDiv.textContent = 'Login realizado com sucesso! Redirecionando...';
                
                // Tentar extrair nome e ID do texto manualmente
                const nomeMatch = responseText.match(/"nome"\s*:\s*"([^"]+)"/);
                const idMatch = responseText.match(/"id"\s*:\s*(\d+)/);
                
                if (nomeMatch && idMatch) {
                    const nome = nomeMatch[1];
                    const id = idMatch[1];
                    
                    sessionStorage.setItem('loggedInUserId', id);
                    sessionStorage.setItem('loggedInUserName', nome);
                    
                    setTimeout(() => {
                        window.location.href = 'welcome.html';
                    }, 1500);
                } else {
                    // Se não conseguir extrair, redireciona mesmo assim
                    setTimeout(() => {
                        window.location.href = 'welcome.html';
                    }, 1500);
                }
            } else {
                messageDiv.style.color = 'red';
                messageDiv.textContent = responseText || 'Erro no login';
            }
            return;
        }
        
        // Se chegou aqui, é JSON válido
        if (response.ok) {
            messageDiv.style.color = 'green';
            messageDiv.textContent = 'Login bem-sucedido! Redirecionando...';
            
            sessionStorage.setItem('loggedInUserId', result.id);
            sessionStorage.setItem('loggedInUserName', result.nome);
            
            setTimeout(() => {
                window.location.href = 'welcome.html';
            }, 1500);
            
        } else {
            messageDiv.style.color = 'red';
            messageDiv.textContent = result.message || result.error || "Email ou senha inválidos.";
        }

    } catch (error) {
        console.error('Erro:', error);
        messageDiv.textContent = 'Erro ao conectar com o servidor.';
        messageDiv.style.color = 'red';
    } finally {
        submitButton.disabled = false;
        submitButton.textContent = originalButtonText;
    }
});

// Adicionar funcionalidade de mostrar/ocultar senha
document.addEventListener('DOMContentLoaded', function() {
    const togglePassword = document.getElementById('togglePassword');
    const senhaInput = document.getElementById('senha');
    
    if (togglePassword && senhaInput) {
        togglePassword.addEventListener('click', function() {
            const type = senhaInput.getAttribute('type') === 'password' ? 'text' : 'password';
            senhaInput.setAttribute('type', type);
            this.querySelector('i').classList.toggle('bi-eye');
            this.querySelector('i').classList.toggle('bi-eye-slash');
        });
    }
});