<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Ошибка 500 - Внутренняя ошибка сервера</title>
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
        <h2>Ошибка 500</h2>
        <p>Внутренняя ошибка сервера</p>
        <p>Что-то пошло не так. Мы уже работаем над исправлением.</p>

        <#if message??>
            <div style="color: red; margin-top: 20px;">
                <strong>Причина:</strong> ${message}
            </div>
        </#if>

        <#if exceptionName?? && (user?? && user.role == "ROLE_ADMIN")>
            <div style="margin-top: 20px; padding: 10px; background: #f0f0f0; text-align: left;">
                <strong>Техническая информация:</strong><br>
                <small>${exceptionName}</small>
            </div>
        </#if>

        <div class="btn-group" style="margin-top: 30px;">
            <a href="javascript:history.back()" class="btn btn-secondary">Вернуться назад</a>
            <a href="/main" class="btn btn-primary">На главную</a>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>
</body>
</html>