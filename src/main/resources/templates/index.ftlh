<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Главная</title>
    <link rel="stylesheet" href="/css/main.css">
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал</h1>
    </div>
    <div>
        <#if patient?? || doctor?? || admin??>
            <div class="user-menu">
                <#if patient??>
                    <a href="/patient/profile" class="btn btn-primary">Личный кабинет пациента</a>
                    <span>Привет, ${patient!''}!</span>
                <#elseif doctor??>
                    <a href="/doctor/profile" class="btn btn-primary">Личный кабинет врача</a>
                    <span>Привет, ${doctor!''}!</span>
                <#elseif admin??>
                    <a href="/admin" class="btn btn-primary">Личный кабинет</a>
                    <span>Привет, Админ</span>
                </#if>
                <form action="/auth/logout" method="post" style="display: inline;">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <button type="submit" class="btn btn-danger">Выйти</button>
                </form>
            </div>
        <#else>
            <div class="btn-group">
                <a href="/auth/register" class="btn btn-success">Зарегистрироваться</a>
                <a href="/auth/login" class="btn btn-primary">Войти</a>
            </div>
        </#if>
    </div>
</div>

<div class="hero">
    <div class="hero-overlay">
        <h2>Добро пожаловать в МедПортал</h2>
        <p>Современная медицина для вашего здоровья</p>

        <a href="/doctor/all" class="btn btn-success">Наши врачи</a>

        <#if patient?? || doctor??>
            <#if patient??>
                <p style="margin-top: 15px;"><strong>Добро пожаловать, ${patient!''} !</strong></p>
            <#elseif doctor??>
                <p style="margin-top: 15px;"><strong>Добро пожаловать, ${doctor!''} !</strong></p>
            </#if>
        </#if>
    </div>
</div>

<div class="content">
    <div class="section">
        <h2>О нашей клинике</h2>
        <p>Мы предоставляем качественные медицинские услуги с заботой о каждом пациенте.</p>
    </div>

    <div class="section">
        <h3>Наши услуги</h3>
        <ul>
            <li>Консультации специалистов</li>
            <li>Диагностика</li>
            <li>Стационарное лечение</li>
            <li>Хирургические операции</li>
            <li>Реабилитация</li>
        </ul>
    </div>

    <div class="section">
        <h3>Контакты</h3>
        <p>Адрес: г. Казань, ул. Сафиуллина, д. 12</p>
        <p>Телефон: +7 (777) 999-42-94</p>
        <p>Email: info@medportal.ru</p>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>
</body>
</html>