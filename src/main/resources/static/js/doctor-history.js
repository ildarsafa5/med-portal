(function() {
    var csrf = getCsrfData();
    var messageContainer = document.createElement('div');
    var section = document.querySelector('.section');
    if (section) section.appendChild(messageContainer);

    function showMessageForId(id, msg, type) {
        var msgDiv = document.getElementById('completeMessage-' + id);
        if (msgDiv) {
            showMessage(msgDiv, msg, type);
        } else {
            showMessage(messageContainer, msg, type);
        }
    }

    window.cancelAppointment = async function(id) {
        if (!confirm('Вы уверены, что хотите отменить запись?')) return;

        try {
            var response = await apiFetch('/appointments/' + id + '/cancel', { method: 'POST' });
            if (response.ok) {
                showMessageForId(id, 'Запись успешно отменена', 'success');
                setTimeout(function() { window.location.reload(); }, 1500);
            } else {
                var errorData = await response.json();
                showMessageForId(id, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessageForId(id, 'Ошибка соединения', 'error');
        }
    };

    window.confirmAppointment = async function(id) {
        if (!confirm('Подтвердить запись?')) return;

        try {
            var response = await apiFetch('/appointments/' + id + '/confirm', { method: 'POST' });
            if (response.ok) {
                showMessageForId(id, 'Запись подтверждена', 'success');
                setTimeout(function() { window.location.reload(); }, 1500);
            } else {
                var errorData = await response.json();
                showMessageForId(id, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessageForId(id, 'Ошибка соединения', 'error');
        }
    };

    window.startAppointment = async function(id) {
        if (!confirm('Начать приём?')) return;

        try {
            var response = await apiFetch('/appointments/' + id + '/start', { method: 'POST' });
            if (response.ok) {
                showMessageForId(id, 'Приём начат', 'success');
                setTimeout(function() { window.location.reload(); }, 1500);
            } else {
                var errorData = await response.json();
                showMessageForId(id, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessageForId(id, 'Ошибка соединения', 'error');
        }
    };

    window.showCompleteForm = function(id) {
        document.getElementById('completeForm-' + id).style.display = 'block';
        document.getElementById('recommendation-' + id).value = '';
        document.getElementById('document-' + id).value = '';
        document.getElementById('completeMessage-' + id).innerHTML = '';
    };

    window.hideCompleteForm = function(id) {
        document.getElementById('completeForm-' + id).style.display = 'none';
        document.getElementById('completeMessage-' + id).innerHTML = '';
    };

    window.completeAppointment = async function(id) {
        var recommendation = document.getElementById('recommendation-' + id).value.trim();
        var fileInput = document.getElementById('document-' + id);
        var file = fileInput.files[0];
        var maxSize = 5 * 1024 * 1024;

        if (file && file.size > maxSize) {
            showMessageForId(id, 'Файл слишком большой. Максимальный размер 5 МБ', 'error');
            return;
        }

        if (file) {
            try {
                var formData = new FormData();
                formData.append('file', file);
                formData.append('folder', 'appointments');

                var uploadResponse = await fetch('/files/upload', {
                    method: 'POST',
                    headers: { [csrf.header]: csrf.token },
                    body: formData
                });

                if (!uploadResponse.ok) {
                    var errorText = await uploadResponse.text();
                    throw new Error(errorText || 'Ошибка загрузки файла');
                }

                var uploadData = await uploadResponse.json();
                await completeAppointmentRequest(id, recommendation, uploadData.filePath);
            } catch (error) {
                showMessageForId(id, 'Ошибка загрузки файла: ' + error.message, 'error');
                return;
            }
        } else {
            await completeAppointmentRequest(id, recommendation, null);
        }
    };

    async function completeAppointmentRequest(id, recommendation, documentPath) {
        var response = await apiFetch('/appointments/' + id + '/complete', {
            method: 'POST',
            body: { recomendation: recommendation || "", documentPath: documentPath }
        });

        if (response.ok) {
            showMessageForId(id, 'Приём завершён', 'success');
            setTimeout(function() { window.location.reload(); }, 1500);
        } else {
            var errorData = await response.json();
            showMessageForId(id, parseErrorMessage(errorData), 'error');
        }
    }

    window.downloadDocument = async function(id, documentPath) {
        try {
            var response = await apiFetch('/files/download', {
                method: 'POST',
                body: { filePath: documentPath }
            });

            if (response.ok) {
                var data = await response.json();
                window.location.href = data.url;
            } else {
                var errorData = await response.json();
                showMessageForId(id, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessageForId(id, 'Ошибка соединения', 'error');
        }
    };
})();