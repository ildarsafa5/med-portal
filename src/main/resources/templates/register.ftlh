<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Регистрация</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>
<div class="header">
    <div>
        <h1>МедПортал - Регистрация</h1>
    </div>
    <div>
        <a href="/main" class="btn btn-secondary">На главную</a>
    </div>
</div>

<div class="content">
    <div class="section">
        <h2>Выберите тип аккаунта</h2>

        <div class="appointment-card">
            <div class="radio-group">
                <input type="radio" name="role" value="patient" id="patient" checked>
                <label for="patient"><strong>Я пациент</strong></label>
            </div>
            <div class="appointment-field">Регистрация для пациентов клиники</div>
        </div>

        <div class="appointment-card">
            <div class="radio-group">
                <input type="radio" name="role" value="doctor" id="doctor">
                <label for="doctor"><strong>Я врач</strong></label>
            </div>
            <div class="appointment-field">Регистрация для медицинских специалистов</div>
        </div>

        <div id="common-fields">
            <div class="form-group">
                <label>Имя:</label>
                <input type="text" id="name" required>
            </div>

            <div class="form-group">
                <label>Фамилия:</label>
                <input type="text" id="surname" required>
            </div>

            <div class="form-group">
                <label>Email:</label>
                <input type="email" id="email" required>
            </div>

            <div class="form-group">
                <label>Пароль:</label>
                <input type="password" id="password" required>
            </div>
        </div>

        <div id="patient-fields" class="hidden">
            <div class="form-group">
                <label>Дата рождения:</label>
                <input type="date" id="dateOfBirth">
            </div>

            <div class="form-group">
                <label>Адрес:</label>
                <input type="text" id="address">
            </div>

            <div class="form-group">
                <label>Телефон:</label>
                <input type="tel" id="phone">
            </div>

            <div class="form-group">
                <label>Номер полиса:</label>
                <input type="text" id="insuranceNumber">
            </div>
        </div>

        <div id="doctor-fields" class="hidden">
            <div class="form-group">
                <label>О себе:</label>
                <textarea id="aboutMe" rows="4"></textarea>
            </div>

            <div class="form-group">
                <label>Онлайн консультации:</label>
                <select id="onlineConsultations">
                    <option value="true">Да</option>
                    <option value="false" selected>Нет</option>
                </select>
            </div>

            <div class="form-group">
                <label>Стоимость приёма (₽):</label>
                <input type="number" id="pricePerVisitRub" step="100">
            </div>

            <div class="form-group">
                <label>Опыт работы (лет):</label>
                <input type="number" id="experienceYears">
            </div>

            <div class="form-group">
                <label>Специализации:</label>
                <select id="specializationIds" multiple style="width: 100%; height: 120px;">
                    <#list specializations as spec>
                        <option value="${spec.id}">${spec.name}</option>
                    </#list>
                </select>
                <small>Для выбора нескольких специализаций удерживайте Ctrl (Cmd)</small>
            </div>
        </div>

        <div class="btn-group">
            <button type="button" id="registerBtn" class="btn btn-success">Зарегистрироваться</button>
            <a href="/main" class="btn btn-secondary">Отмена</a>
        </div>

        <div id="messageContainer"></div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/register.js"></script>
</body>
</html>