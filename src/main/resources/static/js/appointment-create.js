(function() {
    var doctorSelect = document.getElementById('doctorSelect');
    var dateGroup = document.getElementById('dateGroup');
    var dateSelect = document.getElementById('dateSelect');
    var slotsGroup = document.getElementById('slotsGroup');
    var slotsContainer = document.getElementById('slotsContainer');
    var complaintsGroup = document.getElementById('complaintsGroup');
    var complaints = document.getElementById('complaints');
    var bookBtn = document.getElementById('bookBtn');
    var cancelSlotBtn = document.getElementById('cancelSlotBtn');
    var messageContainer = document.getElementById('messageContainer');

    var selectedDoctorId = null;
    var selectedSlot = null;

    function renderSlots(slots) {
        if (!slots || slots.length === 0) {
            slotsContainer.innerHTML = '<p>Нет доступных слотов на выбранную дату</p>';
            return;
        }

        var html = '';
        for (var i = 0; i < slots.length; i++) {
            var slot = slots[i];
            var formattedTime = slot.replace('T', ' ');
            html += '<div class="slot" data-slot="' + slot + '">' + formattedTime + '</div>';
        }
        slotsContainer.innerHTML = html;

        var slotElements = document.querySelectorAll('.slot');
        for (var i = 0; i < slotElements.length; i++) {
            slotElements[i].onclick = function() {
                var allSlots = document.querySelectorAll('.slot');
                for (var j = 0; j < allSlots.length; j++) {
                    allSlots[j].classList.remove('selected-slot');
                }
                this.classList.add('selected-slot');
                selectedSlot = this.getAttribute('data-slot');
                complaintsGroup.style.display = 'block';
            };
        }
    }

    if (doctorSelect) {
        doctorSelect.onchange = function() {
            selectedDoctorId = doctorSelect.value;
            if (selectedDoctorId) {
                dateGroup.style.display = 'block';
                slotsGroup.style.display = 'none';
                complaintsGroup.style.display = 'none';
                dateSelect.value = '';
                slotsContainer.innerHTML = '';
                selectedSlot = null;
            } else {
                dateGroup.style.display = 'none';
                slotsGroup.style.display = 'none';
                complaintsGroup.style.display = 'none';
            }
        };
    }

    if (dateSelect) {
        dateSelect.onchange = function() {
            var date = dateSelect.value;
            if (!date || !selectedDoctorId) return;

            slotsContainer.innerHTML = '<div style="text-align: center; padding: 20px;">Загрузка...</div>';
            slotsGroup.style.display = 'block';
            complaintsGroup.style.display = 'none';

            apiFetch('/working-hours/' + selectedDoctorId + '/slots/' + date, { method: 'GET' })
                .then(function(response) {
                    if (!response.ok) throw new Error('Ошибка загрузки');
                    return response.json();
                })
                .then(function(slots) { renderSlots(slots); })
                .catch(function() {
                    slotsContainer.innerHTML = '<div style="color: red;">Ошибка загрузки доступного времени</div>';
                    showMessage(messageContainer, 'Ошибка загрузки доступного времени', 'error');
                });
        };
    }

    if (cancelSlotBtn) {
        cancelSlotBtn.onclick = function() {
            selectedSlot = null;
            complaintsGroup.style.display = 'none';
            var allSlots = document.querySelectorAll('.slot');
            for (var j = 0; j < allSlots.length; j++) {
                allSlots[j].classList.remove('selected-slot');
            }
        };
    }

    if (bookBtn) {
        bookBtn.onclick = async function() {
            if (!selectedDoctorId) {
                showMessage(messageContainer, 'Выберите врача', 'error');
                return;
            }
            if (!selectedSlot) {
                showMessage(messageContainer, 'Выберите время приёма', 'error');
                return;
            }

            var requestData = {
                doctorId: selectedDoctorId,
                scheduledTime: selectedSlot,
                complaints: complaints.value.trim()
            };

            try {
                var response = await apiFetch('/appointments', {
                    method: 'POST',
                    body: requestData
                });

                if (response.ok) {
                    showMessage(messageContainer, 'Запись успешно создана! Перенаправление...', 'success');
                    setTimeout(function() { window.location.href = '/patient/profile'; }, 2000);
                } else {
                    var errorData = await response.json();
                    showMessage(messageContainer, parseErrorMessage(errorData), 'error');
                }
            } catch (error) {
                showMessage(messageContainer, 'Ошибка соединения', 'error');
            }
        };
    }
})();