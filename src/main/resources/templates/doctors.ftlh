<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Все врачи</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал - Наши врачи</h1>
    </div>
    <div>
        <a href="/main" class="btn btn-primary">Главное меню</a>
    </div>
</div>

<div class="content">
    <div class="section">
        <h2>Список врачей</h2>

        <div style="margin-bottom: 20px; display: flex; gap: 15px; align-items: flex-end; flex-wrap: wrap;">
            <div>
                <label><strong>Специализация:</strong></label><br>
                <select id="specializationFilter" style="min-width: 180px;">
                    <option value="">Все специализации</option>
                    <#if specializations?? && specializations?size gt 0>
                        <#list specializations as spec>
                            <option value="${spec.id}">${spec.name}</option>
                        </#list>
                    </#if>
                </select>
            </div>

            <div>
                <button id="specializationBtn" class="btn btn-primary">По специализации</button>
            </div>

            <div style="border-left: 1px solid #ccc; height: 40px; margin: 0 5px;"></div>

            <div>
                <button id="onlineBtn" class="btn btn-primary">Только онлайн</button>
            </div>

            <div>
                <button id="budgetBtn" class="btn btn-primary">Бюджетные</button>
            </div>

            <div>
                <button id="resetBtn" class="btn btn-secondary">Все врачи</button>
            </div>
        </div>

        <div id="doctorsList">
            <#if doctors?? && doctors?size gt 0>
                <#list doctors as doctor>
                    <div class="doctor-card">
                        <div class="doctor-field">
                            <strong>${doctor.name!''} ${doctor.surname!''}</strong>
                        </div>
                        <div class="doctor-field">
                            <strong>Специализации:</strong>
                            <#if doctor.specializations?? && doctor.specializations?size gt 0>
                                <#list doctor.specializations as spec>${spec.name}<#if spec_has_next>, </#if></#list>
                            <#else>
                                Не указано
                            </#if>
                        </div>
                        <div class="doctor-field">
                            <strong>Контакты:</strong> ${doctor.email!''}
                        </div>
                        <div class="doctor-field">
                            <strong>Онлайн консультации:</strong>
                            <#if doctor.onlineConsultations?? && doctor.onlineConsultations>
                                <span class="online-badge">Доступны</span>
                            <#else>
                                <span class="offline-badge">Не доступны</span>
                            </#if>
                        </div>
                        <div class="doctor-field">
                            <strong>Цена приёма:</strong> ${doctor.pricePerVisitRub!0} ₽
                        </div>
                        <div class="doctor-field">
                            <strong>О себе:</strong> ${doctor.aboutMe!''}
                        </div>
                    </div>
                </#list>
            <#else>
                <p>Врачи не найдены</p>
            </#if>
        </div>

        <div id="messageContainer"></div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/doctors.js"></script>
</body>
</html>