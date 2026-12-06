document.addEventListener('DOMContentLoaded', () => {
    const menuContainer = document.getElementById('userMenu');
    if (!menuContainer) return;

    const creds = sessionStorage.getItem('auth_creds');
    const username = sessionStorage.getItem('username');

    if (creds && username) {
        const initial = username.charAt(0).toUpperCase();
        menuContainer.innerHTML = `
            <div class="profile-trigger" id="profileBtn">
                <div class="profile-avatar">${initial}</div>
                <span>${username}</span>
            </div>
            <div class="profile-dropdown" id="profileDropdown">
                <a href="catalog.html">Мои расходы</a>
                <a href="stats.html">Добавить расход</a>
                <button type="button" class="logout-item" id="logoutAction">Выйти</button>
            </div>
        `;

        const btn = document.getElementById('profileBtn');
        const dropdown = document.getElementById('profileDropdown');

        btn.addEventListener('click', (e) => {
            e.stopPropagation();
            dropdown.classList.toggle('open');
        });

        document.addEventListener('click', () => {
            dropdown.classList.remove('open');
        });

        document.getElementById('logoutAction').addEventListener('click', () => {
            sessionStorage.clear();
            window.location.href = 'login.html';
        });
    } else {
        menuContainer.innerHTML = `
            <div class="auth-buttons">
                <a href="login.html" class="btn-auth btn-auth-login">Вход</a>
                <a href="register.html" class="btn-auth btn-auth-reg">Регистрация</a>
            </div>
        `;
    }
});