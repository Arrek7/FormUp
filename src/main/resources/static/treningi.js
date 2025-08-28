document.addEventListener('DOMContentLoaded', () => {
  const rows = document.querySelectorAll('.training-row');
  rows.forEach(row => {
    const targetId = row.getAttribute('data-target');
    const details = targetId ? document.getElementById(targetId) : null;

    // Umożliw fokus i sterowanie klawiaturą
    row.setAttribute('tabindex', '0');
    row.setAttribute('role', 'button');
    row.setAttribute('aria-controls', targetId || '');
    row.setAttribute('aria-expanded', details && details.style.display !== 'none' ? 'true' : 'false');

    const toggle = () => {
      if (!details) return;
      const isOpen = details.style.display !== 'none';
      details.style.display = isOpen ? 'none' : 'table-row';
      row.setAttribute('aria-expanded', isOpen ? 'false' : 'true');
    };

    row.addEventListener('click', toggle);
    row.addEventListener('keydown', (e) => {
      if (e.key === 'Enter' || e.key === ' ') {
        e.preventDefault();
        toggle();
      }
    });
  });
});

