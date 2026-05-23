function getCsrfData() {
    var tokenMeta = document.querySelector('meta[name="_csrf"]');
    var headerMeta = document.querySelector('meta[name="_csrf_header"]');
    return {
        token: tokenMeta ? tokenMeta.content : '',
        header: headerMeta ? headerMeta.content : ''
    };
}

function parseErrorMessage(errorData) {
    if (!errorData) return 'Произошла ошибка';
    if (errorData.errors) {
        return Object.values(errorData.errors).join(', ');
    } else if (errorData.message) {
        return errorData.message;
    }
    return 'Произошла ошибка';
}

function showMessage(container, msg, type, timeout) {
    timeout = timeout || 3000;
    var color = type === 'error' ? 'red' : 'green';
    var target = typeof container === 'string' ? document.getElementById(container) : container;

    if (target) {
        target.innerHTML = '<div style="color: ' + color + ';">' + msg + '</div>';
        setTimeout(function() { target.innerHTML = ''; }, timeout);
    } else if (type === 'error') {
        alert(msg);
    }
}

function cleanNumber(value) {
    if (!value) return 0;
    var cleaned = String(value).replace(/[^\d.,]/g, '').replace(',', '.');
    var parsed = parseFloat(cleaned);
    return isNaN(parsed) ? 0 : parsed;
}

function apiFetch(url, options) {
    options = options || {};
    var csrf = getCsrfData();
    options.headers = options.headers || {};
    options.headers['Accept'] = 'application/json';

    if (csrf.header && csrf.token) {
        options.headers[csrf.header] = csrf.token;
    }

    if (options.body && typeof options.body === 'object' && !(options.body instanceof FormData)) {
        options.headers['Content-Type'] = 'application/json';
        options.body = JSON.stringify(options.body);
    }

    return fetch(url, options);
}