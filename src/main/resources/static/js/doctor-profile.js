(function() {
    var profileView = document.getElementById('profileView');
    var editForm = document.getElementById('editForm');
    var editBtn = document.getElementById('editProfileBtn');
    var saveBtn = document.getElementById('saveBtn');
    var cancelBtn = document.getElementById('cancelBtn');
    var formMessage = document.getElementById('formMessage');

    function updateDisplay(doctor) {
        document.getElementById('displayName').innerText = doctor.name || '';
        document.getElementById('displaySurname').innerText = doctor.surname || '';
        document.getElementById('displayAboutMe').innerText = doctor.aboutMe || '';
        document.getElementById('displayOnline').innerText = doctor.onlineConsultations ? 'Да' : 'Нет';
        document.getElementById('displayPrice').innerText = doctor.pricePerVisitRub || 0;
        document.getElementById('displayExperience').innerText = doctor.experienceYears || 0;

        if (doctor.specializations && doctor.specializations.length > 0) {
            var specsText = '';
            for (var i = 0; i < doctor.specializations.length; i++) {
                if (i > 0) specsText += ', ';
                specsText += doctor.specializations[i].name;
            }
            document.getElementById('displaySpecs').innerText = specsText;
        } else {
            document.getElementById('displaySpecs').innerText = 'Не указано';
        }

        document.getElementById('editName').value = doctor.name || '';
        document.getElementById('editSurname').value = doctor.surname || '';
        document.getElementById('editAboutMe').value = doctor.aboutMe || '';
        document.getElementById('editOnlineConsultations').value = doctor.onlineConsultations ? 'true' : 'false';
        document.getElementById('editPricePerVisitRub').value = doctor.pricePerVisitRub || 0;
        document.getElementById('editExperienceYears').value = doctor.experienceYears || 0;
    }

    if (editBtn) {
        editBtn.onclick = function() {
            profileView.style.display = 'none';
            editForm.style.display = 'block';
            formMessage.innerHTML = '';
        };
    }

    if (cancelBtn) {
        cancelBtn.onclick = function() {
            profileView.style.display = 'block';
            editForm.style.display = 'none';
            formMessage.innerHTML = '';
        };
    }

    if (saveBtn) {
        saveBtn.onclick = async function() {
            var specSelect = document.getElementById('editSpecializationIds');
            var newSpecIds = [];
            if (specSelect) {
                newSpecIds = Array.from(specSelect.selectedOptions).map(function(opt) { return Number(opt.value); });
            }

            var requestData = {
                name: document.getElementById('editName').value.trim(),
                surname: document.getElementById('editSurname').value.trim(),
                aboutMe: document.getElementById('editAboutMe').value.trim(),
                onlineConsultations: document.getElementById('editOnlineConsultations').value === 'true',
                pricePerVisitRub: cleanNumber(document.getElementById('editPricePerVisitRub').value),
                experienceYears: cleanNumber(document.getElementById('editExperienceYears').value),
                specializationIds: newSpecIds
            };

            try {
                var response = await apiFetch('/doctors', {
                    method: 'PUT',
                    body: requestData
                });

                if (response.ok) {
                    var updatedDoctor = await response.json();
                    updateDisplay(updatedDoctor);
                    showMessage(formMessage, 'Профиль обновлён!', 'success');
                    setTimeout(function() {
                        profileView.style.display = 'block';
                        editForm.style.display = 'none';
                        formMessage.innerHTML = '';
                    }, 1000);
                } else {
                    var errorData = await response.json();
                    showMessage(formMessage, parseErrorMessage(errorData), 'error');
                }
            } catch (error) {
                showMessage(formMessage, 'Ошибка соединения', 'error');
            }
        };
    }
})();