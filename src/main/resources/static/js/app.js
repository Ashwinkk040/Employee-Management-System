const API = '/api/v1/employees';
const $ = id => document.getElementById(id);
const modal = new bootstrap.Modal($('employeeModal'));

// What the table is showing now, so it can be reloaded after edit/delete
let currentView = { url: API, title: 'All employees' };

async function request(url, options = {}) {
    const response = await fetch(url, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });
    if (response.status === 204) return null;
    const body = await response.json().catch(() => null);
    if (!response.ok) {
        throw new Error(body?.message || `Request failed (${response.status})`);
    }
    return body;
}

function showAlert(message, type = 'success') {
    const div = document.createElement('div');
    div.className = `alert alert-${type}`;
    div.textContent = message;
    $('alertBox').replaceChildren(div);
    setTimeout(() => div.remove(), 4000);
}

async function load(url = currentView.url, title = currentView.title) {
    try {
        const employees = await request(url);
        currentView = { url, title };
        $('tableTitle').textContent = `${title} (${employees.length})`;
        render(employees);
    } catch (error) {
        showAlert(error.message, 'danger');
    }
}

function render(employees) {
    const tbody = $('employeeRows');
    tbody.replaceChildren();
    if (employees.length === 0) {
        const cell = tbody.insertRow().insertCell();
        cell.colSpan = 6;
        cell.className = 'text-center text-muted';
        cell.textContent = 'No employees found';
        return;
    }
    employees.forEach(emp => {
        const row = tbody.insertRow();
        [emp.empNo, emp.empName, emp.doj, emp.gender, Number(emp.bsalary).toFixed(2)]
            .forEach(value => row.insertCell().textContent = value); // textContent prevents HTML injection
        row.insertCell().append(
            button('Edit', 'btn-warning me-2', () => openForm(emp)),
            button('Delete', 'btn-danger', () => remove(emp)));
    });
}

function button(label, style, onClick) {
    const btn = document.createElement('button');
    btn.className = `btn btn-sm ${style}`;
    btn.textContent = label;
    btn.addEventListener('click', onClick);
    return btn;
}

// Local date as yyyy-mm-dd (toISOString would give the UTC date)
function today() {
    const now = new Date();
    return new Date(now - now.getTimezoneOffset() * 60000).toISOString().slice(0, 10);
}

function openForm(emp) {
    $('employeeForm').reset();
    $('formError').classList.add('d-none');
    $('modalTitle').textContent = emp ? `Edit Employee #${emp.empNo}` : 'Add Employee';
    $('empNo').value = emp?.empNo ?? '';
    $('empName').value = emp?.empName ?? '';
    $('doj').value = emp?.doj ?? '';
    $('doj').max = today();
        document.querySelectorAll('input[name="gender"]').forEach(r => r.checked = (r.value === emp?.gender));
    $('bsalary').value = emp?.bsalary ?? '';
    modal.show();
}

async function save(event) {
    event.preventDefault();
    const empNo = $('empNo').value;
    const data = {
        empName: $('empName').value.trim(),
        doj: $('doj').value,
                gender: document.querySelector('input[name="gender"]:checked')?.value,
        bsalary: Number($('bsalary').value)
    };
    try {
        await request(empNo ? `${API}/${empNo}` : API, {
            method: empNo ? 'PUT' : 'POST',
            body: JSON.stringify(data)
        });
        modal.hide();
        showAlert(empNo ? 'Employee updated' : 'Employee added');
        load();
    } catch (error) {
        $('formError').textContent = error.message;
        $('formError').classList.remove('d-none');
    }
}

async function remove(emp) {
    if (!confirm(`Delete ${emp.empName}?`)) return;
    try {
        await request(`${API}/${emp.empNo}`, { method: 'DELETE' });
        showAlert('Employee deleted');
        load();
    } catch (error) {
        showAlert(error.message, 'danger');
    }
}

function report(formId, inputId, path, param, title) {
    $(formId).addEventListener('submit', event => {
        event.preventDefault();
        const value = $(inputId).value.trim();
        const query = new URLSearchParams({ [param]: value });
        load(`${API}/reports/${path}?${query}`, `${title} ${value}`);
    });
}
// Name accepts only letters (a-z, A-Z): bad keys are blocked as typed, and pasted/dropped text is cleaned
$('empName').addEventListener('keypress', event => {
    if (!/^[A-Za-z]$/.test(event.key)) event.preventDefault();
});
$('empName').addEventListener('input', event => {
    event.target.value = event.target.value.replace(/[^A-Za-z]/g, '');
});
$('addBtn').addEventListener('click', () => openForm());
$('employeeForm').addEventListener('submit', save);
$('showAllBtn').addEventListener('click', () => load(API, 'All employees'));
report('prefixForm', 'letter', 'prefix', 'letter', 'Names starting with');
report('experienceForm', 'years', 'experience', 'years', 'Minimum years of service:');
report('salaryForm', 'minSalary', 'salary', 'minSalary', 'Salary at least');

load();
