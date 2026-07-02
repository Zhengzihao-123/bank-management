/**
 * 银行业务管理系统 - 主JS
 */

$(function() {
    // 卡号输入自动格式化（每4位加空格）
    $(document).on('input', 'input[name="cardID"]', function() {
        var val = $(this).val().replace(/\D/g, '');  // 去除非数字
        if (val.length > 4) {
            val = val.substring(0, 4) + ' ' + val.substring(4);
        }
        if (val.length > 9) {
            val = val.substring(0, 9) + ' ' + val.substring(9);
        }
        if (val.length > 14) {
            val = val.substring(0, 14) + ' ' + val.substring(14);
        }
        if (val.length > 19) {
            val = val.substring(0, 19);
        }
        $(this).val(val);
    });

    // 密码输入限制为6位数字
    $(document).on('input', 'input[type="password"]', function() {
        $(this).val($(this).val().replace(/\D/g, '').substring(0, 6));
    });

    // 金额输入限制
    $(document).on('input', 'input[type="number"]', function() {
        var val = parseFloat($(this).val());
        if (val < 0) $(this).val(0);
    });

    // 自动隐藏提示消息（5秒后）
    $(document).on('click', '.alert', function() {
        $(this).addClass('d-none');
    });

    // 确认对话框
    $(document).on('submit', 'form[data-confirm]', function(e) {
        if (!confirm($(this).data('confirm') || '确定执行该操作？')) {
            e.preventDefault();
        }
    });
});
