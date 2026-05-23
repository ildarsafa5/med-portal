(function() {
    var showAddFormBtn = document.getElementById('showAddFormBtn');
    var addForm = document.getElementById('addForm');
    var cancelAddBtn = document.getElementById('cancelAddBtn');
    var saveBtn = document.getElementById('saveBtn');
    var addMessage = document.getElementById('addMessage');

    if (showAddFormBtn) {
        showAddFormBtn.onclick = function() {
            addForm.style.display = 'block';
            addMessage.innerHTML = '';
            document.getElementById('dayOfWeek').value = 'MONDAY';
            document.getElementById('startTime').value = '';
            document.getElementById('endTime').value = '';
        };
    }

    if (cancelAddBtn) {
        cancelAddBtn.onclick = function() { addForm.style.display = 'none'; };
    }

    if (saveBtn) {
        saveBtn.onclick = async function() {
            var requestData = {
                dayOfWeek: document.getElementById('dayOfWeek').value,
                startTime: document.getElementById('startTime').value,
                endTime: document.getElementById('endTime').value
            };

            try {
                var response = await apiFetch('/working-hours', {
                    method: 'POST',
                    body: requestData
                });

                if (response.ok) {
                    window.location.href = '/working-hour';
                } else {
                    var error = await response.json();
                    showMessage(addMessage, parseErrorMessage(error), 'error');
                }
            } catch (error) {
                showMessage(addMessage, 'Ошибка соединения', 'error');
            }
        };
    }

    window.deleteWorkingHour = async function(id) {
        if (!confirm('Удалить этот рабочий день?')) return;

        try {
            var response = await apiFetch('/working-hours/' + id, { method: 'DELETE' });

            if (response.ok) {
                var card = document.getElementById('wh-' + id);
                if (card) card.remove();

                var container = document.getElementById('workingHoursList');
                var remainingCards = container.querySelectorAll('.profile-card');
                if (remainingCards.length === 0) {
                    container.innerHTML = '<p id="noDataMessage">Нет добавленных рабочих дней. Нажмите "Добавить рабочий день"</p>';
                }
            } else {
                var error = await response.json();
                alert(parseErrorMessage(error));
            }
        } catch (error) {
            alert('Ошибка соединения');
        }
    };
})();