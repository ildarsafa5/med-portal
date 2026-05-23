<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - История приёмов</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал - Мои записи</h1>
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
        <h2>История приёмов</h2>

        <div id="appointmentsList">
            <#if appointments?? && appointments?size gt 0>
                <#list appointments as appointment>
                    <div class="profile-card appointment-card" id="appointment-${appointment.id}">
                        <div class="profile-field">
                            <strong>Врач:</strong> ${appointment.doctor.name!''} ${appointment.doctor.surname!''}
                        </div>
                        <div class="profile-field">
                            <strong>Специализации:</strong>
                            <#if appointment.doctor.specializations?? && appointment.doctor.specializations?size gt 0>
                                <#list appointment.doctor.specializations as spec>${spec.name}<#if spec_has_next>, </#if></#list>
                            <#else>
                                Не указано
                            </#if>
                        </div>
                        <div class="profile-field">
                            <strong>Дата и время:</strong>
                            <#if appointment.scheduledTime??>
                                <#assign dateTimeStr = appointment.scheduledTime?replace("T", " ") />
                                ${dateTimeStr?substring(0, 16)}
                            <#else>
                                Не указано
                            </#if>
                        </div>
                        <div class="profile-field">
                            <strong>Жалобы:</strong> ${appointment.complaints!''}
                        </div>
                        <div class="profile-field">
                            <strong>Цена при записи:</strong> ${appointment.priceAtBooking!0} ₽
                        </div>
                        <div class="profile-field">
                            <strong>Статус:</strong>
                            <span class="status-${appointment.status!''}">${appointment.status!''}</span>
                        </div>

                        <#if appointment.status == "COMPLETED" && appointment.recommendation?? && appointment.recommendation != ''>
                            <div class="profile-field">
                                <strong>Рекомендации врача:</strong> ${appointment.recommendation}
                            </div>
                        </#if>

                        <#if appointment.status == "COMPLETED" && appointment.documentPath?? && appointment.documentPath != ''>
                            <div class="profile-field document-link">
                                <strong>Результат осмотра:</strong>
                                <a href="#" onclick="downloadDocument(${appointment.id}, '${appointment.documentPath}')">Скачать заключение</a>
                            </div>
                        </#if>

                        <div class="btn-group">
                            <#if appointment.status == "PENDING" || appointment.status == "CONFIRMED">
                                <button onclick="cancelAppointment(${appointment.id})" class="btn btn-danger">Отменить запись</button>
                            </#if>
                        </div>
                    </div>
                </#list>
            <#else>
                <p>Нет записей на приём</p>
            </#if>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Все права защищены.</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/patient-history.js"></script>
</body>
</html>