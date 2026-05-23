<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Управление специализациями</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>Управление специализациями</h1>
    </div>
    <div class="user-menu">
        <a href="/main" class="btn btn-info">Главное меню</a>
        <form action="/auth/logout" method="post" style="display: inline;">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <button type="submit" class="btn btn-danger">Выйти</button>
        </form>
    </div>
</div>

<div class="content">
    <div class="btn-group">
        <button id="showAddFormBtn" class="btn btn-success">Добавить специализацию</button>
    </div>

    <div id="addForm" style="display: none; margin-top: 20px; padding: 15px; border: 1px solid #ddd; background: #f9f9f9;">
        <h3>Новая специализация</h3>
        <div class="form-group">
            <label>Название:</label>
            <input type="text" id="newName" placeholder="Введите название">
        </div>
        <div class="form-group">
            <label>Описание:</label>
            <textarea id="newDescription" rows="4" placeholder="Введите описание"></textarea>
        </div>
        <div class="btn-group">
            <button id="saveBtn" class="btn btn-success">Сохранить</button>
            <button id="cancelAddBtn" class="btn btn-secondary">Отмена</button>
        </div>
        <div id="addMessage"></div>
    </div>

    <div class="section">
        <h2>Список специализаций</h2>
        <div id="specializationsList">
            <#if specializations?? && specializations?size gt 0>
                <#list specializations as spec>
                    <div class="profile-card" id="spec-${spec.id}">
                        <div class="profile-field">
                            <strong>Название:</strong> <span class="spec-name-${spec.id}">${spec.name!''}</span>
                        </div>
                        <div class="profile-field">
                            <strong>Описание:</strong> <span class="spec-desc-${spec.id}">${spec.description!''}</span>
                        </div>
                        <div class="btn-group">
                            <button onclick="showEditForm(${spec.id})" class="btn btn-warning">Изменить</button>
                            <button onclick="deleteSpecialization(${spec.id})" class="btn btn-danger">Удалить</button>
                        </div>
                        <div id="editForm-${spec.id}" style="display: none; margin-top: 15px; padding: 15px; border: 1px solid #ddd; background: #fff;">
                            <div class="form-group">
                                <label>Название:</label>
                                <input type="text" id="editName-${spec.id}" value="${spec.name!''}">
                            </div>
                            <div class="form-group">
                                <label>Описание:</label>
                                <textarea id="editDesc-${spec.id}" rows="4">${spec.description!''}</textarea>
                            </div>
                            <div class="btn-group">
                                <button onclick="updateSpecialization(${spec.id})" class="btn btn-success">Сохранить</button>
                                <button onclick="hideEditForm(${spec.id})" class="btn btn-secondary">Отмена</button>
                            </div>
                            <div id="editMessage-${spec.id}"></div>
                        </div>
                    </div>
                </#list>
            <#else>
                <p>Нет специализаций</p>
            </#if>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Административная панель</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/admin.js"></script>
</body>
</html>