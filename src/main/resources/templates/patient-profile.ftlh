<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Личный кабинет пациента</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал - Личный кабинет</h1>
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
        <h2>Профиль пациента</h2>

        <div id="profileView">
            <div class="profile-card">
                <div class="profile-field">
                    <strong>Имя:</strong> <span id="displayName">${patient.name!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Фамилия:</strong> <span id="displaySurname">${patient.surname!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Email:</strong> ${patient.email!''}
                </div>
                <div class="profile-field">
                    <strong>Адрес:</strong> <span id="displayAddress">${patient.address!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Дата рождения:</strong> <span id="displayDateOfBirth">${patient.dateOfBirth!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Телефон:</strong> <span id="displayPhone">${patient.phone!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Номер полиса:</strong> <span id="displayInsuranceNumber">${patient.insuranceNumber!''}</span>
                </div>
            </div>

            <div class="btn-group">
                <button id="editProfileBtn" class="btn btn-primary">Изменить профиль</button>
                <a href="/appointment/reception" class="btn btn-success">Записаться на приём</a>
                <a href="/appointment/history" class="btn btn-warning">История приёмов</a>
            </div>
        </div>

        <div id="editForm" style="display: none; margin-top: 20px;">
            <h3>Редактирование профиля</h3>
            <form id="updatePatientForm">
                <div class="form-group">
                    <label>Имя:</label>
                    <input type="text" id="editName" value="${patient.name!''}">
                </div>

                <div class="form-group">
                    <label>Фамилия:</label>
                    <input type="text" id="editSurname" value="${patient.surname!''}">
                </div>

                <div class="form-group">
                    <label>Адрес:</label>
                    <input type="text" id="editAddress" value="${patient.address!''}">
                </div>

                <div class="form-group">
                    <label>Дата рождения:</label>
                    <input type="date" id="editDateOfBirth" value="${patient.dateOfBirth!''}">
                </div>

                <div class="form-group">
                    <label>Телефон:</label>
                    <input type="tel" id="editPhone" value="${patient.phone!''}">
                </div>

                <div class="form-group">
                    <label>Номер полиса:</label>
                    <input type="text" id="editInsuranceNumber" value="${patient.insuranceNumber!''}">
                </div>

                <div class="btn-group">
                    <button type="button" id="saveBtn" class="btn btn-success">Сохранить</button>
                    <button type="button" id="cancelBtn" class="btn btn-secondary">Отмена</button>
                </div>
            </form>
            <div id="formMessage"></div>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/patient-profile.js"></script>
</body>
</html>