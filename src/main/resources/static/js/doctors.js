(function() {
    var specializationSelect = document.getElementById('specializationFilter');
    var specializationBtn = document.getElementById('specializationBtn');
    var onlineBtn = document.getElementById('onlineBtn');
    var budgetBtn = document.getElementById('budgetBtn');
    var resetBtn = document.getElementById('resetBtn');
    var doctorsContainer = document.getElementById('doctorsList');
    var messageContainer = document.getElementById('messageContainer');

    function showLoading() {
        doctorsContainer.innerHTML = '<div style="text-align: center; padding: 20px;">Загрузка...</div>';
    }

    function renderDoctors(doctors) {
        if (!doctors || doctors.length === 0) {
            doctorsContainer.innerHTML = '<p>Врачи не найдены</p>';
            return;
        }

        var html = '';
        for (var i = 0; i < doctors.length; i++) {
            var doctor = doctors[i];
            var specs = doctor.specializations && doctor.specializations.length > 0
                ? doctor.specializations.map(function(s) { return s.name; }).join(', ')
                : 'Не указано';
            var onlineBadge = doctor.onlineConsultations
                ? '<span class="online-badge">Доступны</span>'
                : '<span class="offline-badge">Не доступны</span>';

            html += '<div class="doctor-card">' +
                '<div class="doctor-field"><strong>' + (doctor.name || '') + ' ' + (doctor.surname || '') + '</strong></div>' +
                '<div class="doctor-field"><strong>Специализации:</strong> ' + specs + '</div>' +
                '<div class="doctor-field"><strong>Контакты:</strong> ' + (doctor.email || '') + '</div>' +
                '<div class="doctor-field"><strong>Онлайн консультации:</strong> ' + onlineBadge + '</div>' +
                '<div class="doctor-field"><strong>Цена приёма:</strong> ' + (doctor.pricePerVisitRub || 0) + ' ₽</div>' +
                '<div class="doctor-field"><strong>О себе:</strong> ' + (doctor.aboutMe || '') + '</div>' +
                '</div>';
        }
        doctorsContainer.innerHTML = html;
    }

    async function loadDoctors(url) {
        showLoading();
        try {
            var response = await apiFetch(url, { method: 'GET' });
            if (!response.ok) {
                var errorData = await response.json();
                showMessage(messageContainer, parseErrorMessage(errorData), 'error');
                doctorsContainer.innerHTML = '<div style="color: red; text-align: center;">Ошибка загрузки врачей</div>';
                return;
            }
            var doctors = await response.json();
            renderDoctors(doctors);
        } catch (error) {
            showMessage(messageContainer, 'Ошибка соединения', 'error');
            doctorsContainer.innerHTML = '<div style="color: red; text-align: center;">Ошибка загрузки врачей</div>';
        }
    }

    if (specializationBtn) {
        specializationBtn.onclick = function() {
            var specId = specializationSelect.value;
            loadDoctors(specId && specId !== '' ? '/doctors?specializationId=' + specId : '/doctors');
        };
    }
    if (onlineBtn) { onlineBtn.onclick = function() { loadDoctors('/doctors?online=true'); }; }
    if (budgetBtn) { budgetBtn.onclick = function() { loadDoctors('/doctors?budget=true'); }; }
    if (resetBtn) {
        resetBtn.onclick = function() {
            if (specializationSelect) specializationSelect.value = '';
            loadDoctors('/doctors');
        };
    }
})();