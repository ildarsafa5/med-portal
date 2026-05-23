<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Ошибка 401 - Не авторизован</title>
    <link rel="stylesheet" href="/css/main.css">
</head>
<body>
<div class="header">
    <div>
        <h1>МедПортал</h1>
    </div>
    <div>
        <a href="/main" class="btn btn-primary">На главную</a>
    </div>
</div>

<div class="content">
    <div class="section" style="text-align: center;">
        <h2>Ошибка 401</h2>
        <p>Требуется авторизация</p>
        <p>Для доступа к этой странице необходимо войти в систему.</p>

        <#if message??>
            <div style="color: red; margin-top: 20px;">
                <strong>Причина:</strong> ${message}
            </div>
        </#if>

        <div class="btn-group" style="margin-top: 30px;">
            <a href="/auth/login" class="btn btn-success">Войти</a>
            <a href="/main" class="btn btn-primary">На главную</a>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>
</body>
</html>