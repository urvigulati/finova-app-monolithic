// Auto-dismissing, closable success alerts
(function () {
    var AUTO_DISMISS_MS = 4000;
    var FADE_MS = 400;

    function dismiss(alert) {
        alert.classList.add('fade-out');
        setTimeout(function () {
            if (alert.parentNode) {
                alert.parentNode.removeChild(alert);
            }
        }, FADE_MS);
    }

    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('.alert-success').forEach(function (alert) {
            var timer = setTimeout(function () {
                dismiss(alert);
            }, AUTO_DISMISS_MS);

            var closeBtn = alert.querySelector('.alert-close');
            if (closeBtn) {
                closeBtn.addEventListener('click', function () {
                    clearTimeout(timer);
                    dismiss(alert);
                });
            }
        });
    });
})();
