(function() {
    var messageContainer = document.createElement('div');
    var section = document.querySelector('.section');
    if (section) section.appendChild(messageContainer);

    window.cancelAppointment = async function(id) {
        if (!confirm('Вы уверены, что хотите отменить запись?')) return;

        try {
            var response = await apiFetch('/appointments/' + id + '/cancel', { method: 'POST' });

            if (response.ok) {
                showMessage(messageContainer, 'Запись успешно отменена', 'success');
                setTimeout(function() { window.location.reload(); }, 1500);
            } else {
                var errorData = await response.json();
                showMessage(messageContainer, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessage(messageContainer, 'Ошибка соединения', 'error');
        }
    };

    window.downloadDocument = async function(id, documentPath) {
        try {
            var response = await apiFetch('/files/download', {
                method: 'POST',
                body: { filePath: documentPath }
            });

            if (response.ok) {
                var data = await response.json();
                var link = document.createElement('a');
                link.href = data.url;
                link.download = '';
                link.click();
            } else {
                var errorData = await response.json();
                showMessage(messageContainer, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessage(messageContainer, 'Ошибка соединения', 'error');
        }
    };
})();