<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Запись на приём</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>
<div class="header">
    <div>
        <h1>МедПортал - Запись на приём</h1>
    </div>
    <div>
        <a href="/main" class="btn btn-info">Главное меню</a>
        <form action="/auth/logout" method="post" style="display: inline;">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <button type="submit" class="btn btn-danger">Выйти</button>
        </form>
    </div>
</div>

<div class="content">
    <div class="section">
        <h2>Запись на приём</h2>

        <div class="form-group">
            <label for="doctorSelect">Выберите врача:</label>
            <select id="doctorSelect">
                <option value="">-- Выберите врача --</option>
                <#if doctors?? && doctors?size gt 0>
                    <#list doctors as doctor>
                        <option value="${doctor.id}">${doctor.name!''} ${doctor.surname!''} - ${doctor.specializations[0].name!''}</option>
                    </#list>
                </#if>
            </select>
        </div>

        <div class="form-group" id="dateGroup" style="display: none;">
            <label for="dateSelect">Выберите дату:</label>
            <input type="date" id="dateSelect">
        </div>

        <div id="slotsGroup" style="display: none;">
            <h3>Доступное время:</h3>
            <div id="slotsContainer"></div>
        </div>

        <div id="complaintsGroup" style="display: none;">
            <div class="form-group">
                <label for="complaints">Жалобы:</label>
                <textarea id="complaints" rows="4" placeholder="Опишите ваши жалобы"></textarea>
            </div>
            <button id="bookBtn" class="btn btn-success">Записаться</button>
            <button id="cancelSlotBtn" class="btn btn-secondary">Отменить выбор</button>
        </div>

        <div id="messageContainer"></div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>
<script src="/js/common.js"></script>
<script src="/js/appointment-create.js"></script>
</body>
</html>