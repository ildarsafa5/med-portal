<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Личный кабинет врача</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал - Личный кабинет врача</h1>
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
        <h2>Профиль врача</h2>

        <div id="profileView">
            <div class="profile-card">
                <div class="profile-field">
                    <strong>Имя:</strong> <span id="displayName">${doctor.name!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Фамилия:</strong> <span id="displaySurname">${doctor.surname!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Email:</strong> ${doctor.email!''}
                </div>
                <div class="profile-field">
                    <strong>О себе:</strong> <span id="displayAboutMe">${doctor.aboutMe!''}</span>
                </div>
                <div class="profile-field">
                    <strong>Онлайн консультации:</strong> <span id="displayOnline">${doctor.onlineConsultations?then('Да', 'Нет')}</span>
                </div>
                <div class="profile-field">
                    <strong>Цена приёма:</strong> <span id="displayPrice">${doctor.pricePerVisitRub!0}</span> ₽
                </div>
                <div class="profile-field">
                    <strong>Опыт работы:</strong> <span id="displayExperience">${doctor.experienceYears!0}</span> лет
                </div>
                <div class="profile-field">
                    <strong>Специализации:</strong>
                    <span id="displaySpecs">
                        <#if doctor.specializations?? && doctor.specializations?size gt 0>
                            <#list doctor.specializations as spec>${spec.name}<#if spec_has_next>, </#if></#list>
                        <#else>
                            Не указано
                        </#if>
                    </span>
                </div>
            </div>

            <div class="btn-group">
                <button id="editProfileBtn" class="btn btn-primary">Изменить профиль</button>
                <a href="/working-hour" class="btn btn-success">Часы работы</a>
                <a href="/appointment/history" class="btn btn-warning">История приёмов</a>
            </div>
        </div>

        <div id="editForm" style="display: none; margin-top: 20px;">
            <h3>Редактирование профиля</h3>
            <form id="updateDoctorForm">
                <div class="form-group">
                    <label>Имя:</label>
                    <input type="text" id="editName" value="${doctor.name!''}">
                </div>

                <div class="form-group">
                    <label>Фамилия:</label>
                    <input type="text" id="editSurname" value="${doctor.surname!''}">
                </div>

                <div class="form-group">
                    <label>О себе:</label>
                    <textarea id="editAboutMe" rows="4">${doctor.aboutMe!''}</textarea>
                </div>

                <div class="form-group">
                    <label>Онлайн консультации:</label>
                    <select id="editOnlineConsultations">
                        <option value="true" <#if doctor.onlineConsultations>selected</#if>>Да</option>
                        <option value="false" <#if !doctor.onlineConsultations>selected</#if>>Нет</option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Цена приёма (₽):</label>
                    <input type="text" id="editPricePerVisitRub" value="${doctor.pricePerVisitRub!0}" inputmode="numeric" pattern="\d*">
                </div>

                <div class="form-group">
                    <label>Опыт работы (лет):</label>
                    <input type="text" id="editExperienceYears" value="${doctor.experienceYears!0}" inputmode="numeric" pattern="\d*">
                </div>

                <div class="form-group">
                    <label>Специализации:</label>
                    <select id="editSpecializationIds" multiple style="width: 100%; height: 120px;">
                        <#if specializations?? && specializations?size gt 0>
                            <#list specializations as spec>
                                <option value="${spec.id}"
                                        <#if doctor.specializations?? && doctor.specializations?map(s -> s.id)?seq_contains(spec.id)>selected</#if>
                                >${spec.name}</option>
                            </#list>
                        </#if>
                    </select>
                    <small>Для выбора нескольких удерживайте Ctrl (Cmd)</small>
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
<script src="/js/doctor-profile.js"></script>
</body>
</html>