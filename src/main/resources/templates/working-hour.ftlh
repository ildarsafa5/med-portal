<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>МедПортал - Расписание работы</title>
    <link rel="stylesheet" href="/css/main.css">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
</head>
<body>

<div class="header">
    <div>
        <h1>МедПортал - Расписание работы</h1>
    </div>
    <div>
        <a href="/doctor/profile" class="btn btn-info">Назад в кабинет</a>
        <form action="/auth/logout" method="post" style="display: inline;">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <button type="submit" class="btn btn-danger">Выйти</button>
        </form>
    </div>
</div>

<div class="content">
    <div class="section">
        <h2>Моё расписание</h2>
        <p>Здесь указаны дни и время, когда вы работаете</p>

        <div class="btn-group">
            <button id="showAddFormBtn" class="btn btn-success">Добавить рабочий день</button>
        </div>

        <div id="addForm" style="display: none; margin-top: 20px; padding: 15px; border: 1px solid #ddd; background: #f9f9f9;">
            <h3>Добавить рабочий день</h3>
            <div class="form-group">
                <label>День недели:</label>
                <select id="dayOfWeek">
                    <option value="MONDAY">Понедельник</option>
                    <option value="TUESDAY">Вторник</option>
                    <option value="WEDNESDAY">Среда</option>
                    <option value="THURSDAY">Четверг</option>
                    <option value="FRIDAY">Пятница</option>
                    <option value="SATURDAY">Суббота</option>
                    <option value="SUNDAY">Воскресенье</option>
                </select>
            </div>
            <div class="form-group">
                <label>Начало работы:</label>
                <input type="time" id="startTime">
            </div>
            <div class="form-group">
                <label>Окончание работы:</label>
                <input type="time" id="endTime">
            </div>
            <div class="btn-group">
                <button id="saveBtn" class="btn btn-success">Сохранить</button>
                <button id="cancelAddBtn" class="btn btn-secondary">Отмена</button>
            </div>
            <div id="addMessage"></div>
        </div>

        <div id="workingHoursList" style="margin-top: 20px;">
            <#if workingHours?? && workingHours?size gt 0>
                <#list workingHours as wh>
                    <div class="profile-card" id="wh-${wh.id}">
                        <div class="profile-field">
                            <strong>День:</strong>
                            <#if wh.dayOfWeek == "MONDAY">Понедельник
                            <#elseif wh.dayOfWeek == "TUESDAY">Вторник
                            <#elseif wh.dayOfWeek == "WEDNESDAY">Среда
                            <#elseif wh.dayOfWeek == "THURSDAY">Четверг
                            <#elseif wh.dayOfWeek == "FRIDAY">Пятница
                            <#elseif wh.dayOfWeek == "SATURDAY">Суббота
                            <#elseif wh.dayOfWeek == "SUNDAY">Воскресенье
                            </#if>
                        </div>
                        <div class="profile-field">
                            <strong>Время работы:</strong> ${wh.startTime} - ${wh.endTime}
                        </div>
                        <div class="btn-group">
                            <button onclick="deleteWorkingHour(${wh.id})" class="btn btn-danger">Удалить</button>
                        </div>
                    </div>
                </#list>
            <#else>
                <p id="noDataMessage">Нет добавленных рабочих дней. Нажмите "Добавить рабочий день"</p>
            </#if>
        </div>
    </div>
</div>

<div class="footer">
    <p>© 2025 МедПортал. Расписание работы</p>
</div>

<script src="/js/common.js"></script>
<script src="/js/working-hour.js"></script>
</body>
</html>