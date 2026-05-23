(function() {
    var showAddFormBtn = document.getElementById('showAddFormBtn');
    var addForm = document.getElementById('addForm');
    var cancelAddBtn = document.getElementById('cancelAddBtn');
    var saveBtn = document.getElementById('saveBtn');
    var addMessage = document.getElementById('addMessage');
    var specializationsList = document.getElementById('specializationsList');

    if (showAddFormBtn) {
        showAddFormBtn.onclick = function() {
            addForm.style.display = 'block';
            addMessage.innerHTML = '';
            document.getElementById('newName').value = '';
            document.getElementById('newDescription').value = '';
        };
    }

    if (cancelAddBtn) {
        cancelAddBtn.onclick = function() { addForm.style.display = 'none'; };
    }

    if (saveBtn) {
        saveBtn.onclick = async function() {
            var name = document.getElementById('newName').value.trim();
            var description = document.getElementById('newDescription').value.trim();

            try {
                var response = await apiFetch('/specializations', {
                    method: 'POST',
                    body: { name: name, description: description }
                });

                if (response.ok) {
                    window.location.href = '/admin';
                } else {
                    var errorData = await response.json();
                    showMessage(addMessage, parseErrorMessage(errorData), 'error');
                }
            } catch (error) {
                showMessage(addMessage, 'Ошибка соединения', 'error');
            }
        };
    }

    window.updateSpecialization = async function(id) {
        var name = document.getElementById('editName-' + id).value.trim();
        var description = document.getElementById('editDesc-' + id).value.trim();
        var msgDiv = document.getElementById('editMessage-' + id);

        try {
            var response = await apiFetch('/specializations/' + id, {
                method: 'PUT',
                body: { name: name, description: description }
            });

            if (response.ok) {
                var updated = await response.json();
                document.querySelector('.spec-name-' + id).innerText = updated.name;
                document.querySelector('.spec-desc-' + id).innerText = updated.description || '';
                document.getElementById('editName-' + id).value = updated.name;
                document.getElementById('editDesc-' + id).value = updated.description || '';
                showMessage(msgDiv, 'Обновлено!', 'success');
                setTimeout(function() { hideEditForm(id); }, 1000);
            } else {
                var errorData = await response.json();
                showMessage(msgDiv, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessage(msgDiv, 'Ошибка соединения', 'error');
        }
    };

    window.deleteSpecialization = async function(id) {
        if (!confirm('Удалить специализацию?')) return;

        try {
            var response = await apiFetch('/specializations/' + id, { method: 'DELETE' });

            if (response.ok) {
                document.getElementById('spec-' + id).remove();
                if (specializationsList.children.length === 0) {
                    specializationsList.innerHTML = '<p>Нет специализаций</p>';
                }
            } else {
                var errorData = await response.json();
                showMessage(addMessage, parseErrorMessage(errorData), 'error');
            }
        } catch (error) {
            showMessage(addMessage, 'Ошибка соединения', 'error');
        }
    };

    window.showEditForm = function(id) {
        document.getElementById('editForm-' + id).style.display = 'block';
    };

    window.hideEditForm = function(id) {
        document.getElementById('editForm-' + id).style.display = 'none';
        document.getElementById('editMessage-' + id).innerHTML = '';
    };
})();