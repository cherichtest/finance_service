document.addEventListener('DOMContentLoaded', () => {

    const registerForm = document.getElementById('registerForm');
    if (registerForm) {
        registerForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const data = {
                name: document.getElementById('name').value,
                surname: document.getElementById('surname').value,
                username: document.getElementById('username').value,
                password: document.getElementById('password').value
            };

            try {
                const response = await fetch('/api/auth/register', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });

                const msgElement = document.getElementById('registerMessage');
                if (response.ok) {
                    msgElement.style.color = 'green';
                    msgElement.textContent = 'Регистрация успешна! Теперь вы можете войти.';
                    setTimeout(() => window.location.href = 'login.html', 1500);
                } else {
                    const err = await response.json();
                    msgElement.style.color = 'red';
                    msgElement.textContent = 'Ошибка: ' + (err.message || 'Не удалось зарегистрироваться');
                }
            } catch (error) {
                console.error('Error:', error);
            }
        });
    }

    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;

            const credentials = btoa(username + ':' + password);

            try {
                const response = await fetch('/api/posts', {
                    method: 'GET',
                    headers: { 'Authorization': 'Basic ' + credentials }
                });

                const msgElement = document.getElementById('loginMessage');
                if (response.ok) {
                    sessionStorage.setItem('auth_creds', credentials);
                    sessionStorage.setItem('username', username);
                    window.location.href = 'catalog.html';
                } else {
                    msgElement.textContent = 'Неверный логин или пароль';
                }
            } catch (error) {
                console.error('Error:', error);
            }
        });
    }
});