(function() {
    var originalData = {
        name: document.getElementById('displayName') ? document.getElementById('displayName').innerText : '',
        surname: document.getElementById('displaySurname') ? document.getElementById('displaySurname').innerText : '',
        address: document.getElementById('displayAddress') ? document.getElementById('displayAddress').innerText : '',
        dateOfBirth: document.getElementById('displayDateOfBirth') ? document.getElementById('displayDateOfBirth').innerText : '',
        phone: document.getElementById('displayPhone') ? document.getElementById('displayPhone').innerText : '',
        insuranceNumber: document.getElementById('displayInsuranceNumber') ? document.getElementById('displayInsuranceNumber').innerText : ''
    };

    var profileView = document.getElementById('profileView');
    var editForm = document.getElementById('editForm');
    var editBtn = document.getElementById('editProfileBtn');
    var saveBtn = document.getElementById('saveBtn');
    var cancelBtn = document.getElementById('cancelBtn');
    var formMessage = document.getElementById('formMessage');

    function updateDisplay(patient) {
        document.getElementById('displayName').innerText = patient.name || '';
        document.getElementById('displaySurname').innerText = patient.surname || '';
        document.getElementById('displayAddress').innerText = patient.address || '';
        document.getElementById('displayDateOfBirth').innerText = patient.dateOfBirth || '';
        document.getElementById('displayPhone').innerText = patient.phone || '';
        document.getElementById('displayInsuranceNumber').innerText = patient.insuranceNumber || '';

        document.getElementById('editName').value = patient.name || '';
        document.getElementById('editSurname').value = patient.surname || '';
        document.getElementById('editAddress').value = patient.address || '';
        document.getElementById('editDateOfBirth').value = patient.dateOfBirth || '';
        document.getElementById('editPhone').value = patient.phone || '';
        document.getElementById('editInsuranceNumber').value = patient.insuranceNumber || '';

        originalData.name = patient.name || '';
        originalData.surname = patient.surname || '';
        originalData.address = patient.address || '';
        originalData.dateOfBirth = patient.dateOfBirth || '';
        originalData.phone = patient.phone || '';
        originalData.insuranceNumber = patient.insuranceNumber || '';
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
            var requestData = {
                name: document.getElementById('editName').value.trim(),
                surname: document.getElementById('editSurname').value.trim(),
                address: document.getElementById('editAddress').value.trim(),
                dateOfBirth: document.getElementById('editDateOfBirth').value,
                phone: document.getElementById('editPhone').value.trim(),
                insuranceNumber: document.getElementById('editInsuranceNumber').value.trim()
            };

            try {
                var response = await apiFetch('/patients', {
                    method: 'PUT',
                    body: requestData
                });

                if (response.ok) {
                    var updatedPatient = await response.json();
                    updateDisplay(updatedPatient);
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