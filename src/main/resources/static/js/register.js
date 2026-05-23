(function() {
    var patientRadio = document.getElementById('patient');
    var doctorRadio = document.getElementById('doctor');
    var patientFields = document.getElementById('patient-fields');
    var doctorFields = document.getElementById('doctor-fields');
    var registerBtn = document.getElementById('registerBtn');
    var messageContainer = document.getElementById('messageContainer');

    function toggleForms() {
        if (patientRadio.checked) {
            patientFields.classList.remove('hidden');
            doctorFields.classList.add('hidden');
        } else {
            patientFields.classList.add('hidden');
            doctorFields.classList.remove('hidden');
        }
    }

    if (patientRadio && doctorRadio) {
        patientRadio.addEventListener('change', toggleForms);
        doctorRadio.addEventListener('change', toggleForms);
        toggleForms();
    }

    if (registerBtn) {
        registerBtn.addEventListener('click', async function() {
            var role = document.querySelector('input[name="role"]:checked').value;
            messageContainer.innerHTML = '';

            var commonData = {
                name: document.getElementById('name').value.trim(),
                surname: document.getElementById('surname').value.trim(),
                email: document.getElementById('email').value.trim(),
                password: document.getElementById('password').value
            };

            var url = '';
            var requestData = {};

            if (role === 'patient') {
                url = '/patients';
                requestData = {
                    ...commonData,
                    dateOfBirth: document.getElementById('dateOfBirth').value,
                    address: document.getElementById('address').value.trim(),
                    phone: document.getElementById('phone').value.trim(),
                    insuranceNumber: document.getElementById('insuranceNumber').value.trim()
                };
            } else {
                url = '/doctors';
                var specializationSelect = document.getElementById('specializationIds');
                var selectedSpecs = Array.from(specializationSelect.selectedOptions).map(function(opt) { return Number(opt.value); });

                requestData = {
                    ...commonData,
                    aboutMe: document.getElementById('aboutMe').value.trim(),
                    onlineConsultations: document.getElementById('onlineConsultations').value === 'true',
                    pricePerVisitRub: parseFloat(document.getElementById('pricePerVisitRub').value) || 0,
                    experienceYears: parseInt(document.getElementById('experienceYears').value) || 0,
                    specializationIds: selectedSpecs
                };
            }

            try {
                var response = await apiFetch(url, {
                    method: 'POST',
                    body: requestData
                });

                if (response.ok) {
                    showMessage(messageContainer, 'Регистрация прошла успешно! Перенаправление на страницу входа...', 'success');
                    setTimeout(function() { window.location.href = '/auth/login'; }, 2000);
                } else {
                    var contentType = response.headers.get('content-type');
                    var errorMessage = 'Ошибка регистрации';

                    if (contentType && contentType.includes('application/json')) {
                        try {
                            var errorData = await response.json();
                            errorMessage = parseErrorMessage(errorData);
                        } catch (e) {
                            errorMessage = await response.text();
                        }
                    } else {
                        errorMessage = await response.text();
                    }
                    showMessage(messageContainer, errorMessage, 'error');
                }
            } catch (error) {
                console.error('Ошибка:', error);
                showMessage(messageContainer, 'Ошибка соединения с сервером.', 'error');
            }
        });
    }
})();