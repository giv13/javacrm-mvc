$(document).ready(function() {
    //Фикс Select2 - https://select2.org/troubleshooting/common-problems
    $.fn.modal.Constructor.prototype.enforceFocus = function() {};
    $(document)
    //Автофокус на первом поле ввода
    .on('shown.bs.modal', '.modal', function () {
        var focused = $(this).find('form .form-group input[data-focused="1"]').eq(0);
        if (!focused.length) focused = $(this).find('form .form-group input').eq(0);
        focused.focus();
    })
    //Подстановка значений записи
    .on('show.bs.modal', '.modal', function (e) {
        var modal = $(this),
            form = modal.find('form'),
            a = $(e.relatedTarget),
            action = a.data('action'),
            record = a.data('record'),
            hideFooter = a.data('hide-footer');
        if (action) {
            form.attr('action', action);
        }
        if (action && record) {
            $.each(record, function(key, value) {
                if (typeof value === 'object' && value !== null) {
                    if ($.isArray(value)) {
                        var input = form.find('[name="' + key + '[]"]'),
                            table = form.find('table[name="' + key + '"]');
                        if (input.length) {
                            input.prop('checked', false).find(':selected').prop('selected', false);
                            $.each(value, function(i, val) {
                                input.filter('[value="' + val.id + '"]').prop('checked', true);
                                input.find('[value="' + val.id + '"]').prop('selected', true);
                            });
                            if (input.hasClass('data-select')) input.trigger('change.select2');
                        }
                        else if (table.length) {
                            var nameStart = key;
                            $.each(value, function(i, val) {
                                var row = $(table).find('tbody tr').eq(0).clone().removeAttr('class');
                                $.each(val, function(key, val) {
                                    var cell = $(row).find('[data-name="' + key + '"]');
                                    if (cell.attr('type')) {
                                        cell.attr('name', nameStart + '[' + (i + 1) + '][' + key + ']');
                                        if (cell.attr('type') == 'checkbox' || cell.attr('type') == 'radio') {
                                            cell.filter('[value="' + val + '"]').prop('checked', true);
                                        } else {
                                            cell.val(val);
                                        }
                                    } else {
                                        cell.html(val);
                                    }
                                    if (cell.data('readonly') && val) {
                                        cell.attr('readonly', true);
                                    }
                                    if (key == 'id') {
                                        var links = $(row).find('a[data-action$="/0"]');
                                        $.each(links, function() {
                                            $(this).attr('data-action', $(this).attr('data-action').replace('/0', '/' + val));
                                        });
                                    }
                                });
                                row.appendTo($(table).find('tbody'));
                            });
                            $('[name$="[phone]"]').inputmask('+7 (999) 999-99-99');
                            setDatePicker($('[name$="[payday]"]'));
                        }
                    }
                    else {
                        $.each(value, function(key2, value2) {
                            var input = form.find('[name="' + key + '[' + key2 + ']"]');
                            input.val(value2);
                            if (input.data('readonly')) {
                                if (input.val()) input.attr('readonly', true);
                                else input.attr('readonly', false);
                            }
                        });
                    }
                }
                else if ($.isArray(tryJsonToArray(value))) {
                    var input = form.find('[name="' + key + '[]"]');
                    input.find(':selected').prop('selected', false);
                    $.each(JSON.parse(value), function(i, val) {
                        input.find('[value="' + val + '"]').prop('selected', true);
                    });
                    if (input.hasClass('data-select')) input.trigger('change.select2');
                }
                else {
                    var input = form.find('[name="' + key + '"]');
                    if (!input.length) input = form.find('[data-name="' + key + '"]');
                    if (!input.parents('table').length) {
                        if (input.attr('type') == 'checkbox' || input.attr('type') == 'radio') {
                            input.filter('[value="' + value + '"]').prop('checked', true);
                        }
                        else if (input.attr('type') == 'file') {
                            var uploadedImage = input.parent().find('.uploaded-image');
                            if (uploadedImage.length) {
                                uploadedImage.find('img').attr('src', value ? (value + '?d=' + (+ new Date())) : '');
                                uploadedImage.find('input[type="hidden"]').val(value);
                            }
                            var uploadedFile = input.parent().find('.uploaded-file');
                            if (uploadedFile.length) {
                                uploadedFile.find('a').attr('href', value ? (value + '?d=' + (+ new Date())) : '').text(value);
                                uploadedFile.find('input[type="hidden"]').val(value);
                            }
                        }
                        else {
                            input.val(value);
                            if (input.data('readonly')) {
                                if (input.val()) input.attr('readonly', true);
                                else input.attr('readonly', false);
                            }
                            if (input.is('textarea')) input.change();
                            if (input.hasClass('data-select')) input.trigger('change.select2');
                        }
                    }
                }
            });
        }
        if (hideFooter) {
            modal.find('.modal-footer').hide();
        }
    })
    //Очистка от ошибок
    .on('hide.bs.modal', '.modal', function (e) {
        var modal = $(this),
            form = modal.find('form');
        form.find('[type="checkbox"]').prop('checked', false);
        form.find('table[name] tbody tr:not([class])').remove();
        form.find('.form-group').removeClass('has-error').find('.help-block').remove();
        modal.find('.modal-footer').removeAttr('style');
    });

    //Начальные настройки для Noty
    Noty.overrideDefaults({
        timeout: 3000,
        progressBar: false
    });
    if (typeof noty != 'undefined') {
        new Noty({
            type: noty.type,
            text: noty.text
        }).show();
    }

    //Маски ввода
    $('[name="phone"], [name="client_number"], [name$="[phone]"]').inputmask('+7 (999) 999-99-99');

    //Всплывающие подсказки
    $('body').tooltip({
        selector: '[data-toggle="tooltip"]',
        container: 'body',
        html: true
    });

    //Загруженные изображения и файлы
    $('.uploaded-image > i').click(function() {
       var parent = $(this).parent();
       parent.find('img').attr('src', '');
       parent.find('input[type="hidden"]').val('');
    });
    $('.uploaded-file > i').click(function() {
        var parent = $(this).parent();
        parent.find('a').attr('href', '');
        parent.find('input[type="hidden"]').val('');
    });

    //Таблицы
    if (typeof $.fn.dataTable === 'function') {
        $.extend(true, $.fn.dataTable.defaults, {
            dom:
                "<'row'<'col-sm-6'l><'col-sm-6'f>>" +
                "<'row'<'col-sm-12 table-responsive'tr>>" +
                "<'row'<'col-sm-5'i><'col-sm-7'p>>",
            renderer: 'bootstrap'
        });
    }
    var table = $('.data-table');
    if (table.length) {
        table.each(function(i, el) {
            var order = [];
            if ($(el).is('[data-table-col][data-table-dir]')) {
                order = [$(el).data('table-col'), $(el).data('table-dir')];
            }
            table = $(el).DataTable({
                'bSortCellsTop': true,
                'language': {
                    'url': '//cdn.datatables.net/plug-ins/1.10.13/i18n/Russian.json'
                },
                'columnDefs': [{
                    'targets': 'table-control',
                    'searchable': false,
                    'sortable': false
                }],
                'order': order,
                'iDisplayLength': 100,
                'initComplete': function() {
                    var t = this,
                        columns = t.api().columns()[0].length,
                        selectable = t.api().columns('[data-selectable="true"]'),
                        summable = t.api().columns('[data-summable="true"]');
                    if (selectable[0].length || summable[0].length) {
                        var tr = $('<tr class="data-table-filters"></tr>');
                        for (var i = 0; i < columns; i++) {
                            tr.append('<th></th>');
                        }
                        tr.appendTo($(t).find('thead'));

                        selectable.every(function() {
                            var column = this;
                            var select = $('<select class="form-control"><option value="">Не выбрано</option></select>')
                                .appendTo(tr.find('th').eq(column.index()).empty())
                                .on('change', function() {
                                    var val = $.fn.dataTable.util.escapeRegex($(this).val());
                                    column
                                        .search(val ? '^' + val + '$' : '', true, false)
                                        .draw();
                                    summable.every(function() {
                                        dtSummable(t, tr, this.index());
                                    });
                                });
                            column.data().unique().sort().each(function(d) {
                                text = d.replace(/<[^>]+>/g, '');
                                select.append('<option value="' + text + '">' + text + '</option>');
                            });
                            if ($(column.header()).attr('data-select2')) select.select2({ width: "100%", matcher: modelMatcher });
                        });

                        summable.every(function() {
                            dtSummable(t, tr, this.index());
                        });
                    }
                }
            });

            if ($('.trashed-filter').length) {
                $('.trashed-filter .btn').click(function () {
                    $('.trashed-filter .btn').removeClass('focus');
                    $(this).addClass('focus');
                    $.fn.dataTable.ext.search.pop();
                    var trashed = $(this).data('trashed');
                    var group = $('.group-filter .btn.focus').data('group');
                    $.fn.dataTable.ext.search.push(
                        function(settings, data, dataIndex) {
                            return (trashed == 'all' ? 1 : $(table.row(dataIndex).node()).attr('data-trashed') == trashed) && (group === undefined || group == 'all' ? 1 : $(table.row(dataIndex).node()).attr('data-group') == group);
                        }
                    );
                    table.draw();
                });
                $('.trashed-filter .btn').eq(0).click();
            }

            if ($('.group-filter').length) {
                $('.group-filter .btn').click(function () {
                    $('.group-filter .btn').removeClass('focus');
                    $(this).addClass('focus');
                    $.fn.dataTable.ext.search.pop();
                    var group = $(this).data('group');
                    var trashed = $('.trashed-filter .btn.focus').data('trashed');
                    $.fn.dataTable.ext.search.push(
                        function(settings, data, dataIndex) {
                            return (group == 'all' ? 1 : $(table.row(dataIndex).node()).attr('data-group') == group) && (trashed === undefined || trashed == 'all' ? 1 : $(table.row(dataIndex).node()).attr('data-trashed') == trashed);
                        }
                    );
                    table.draw();
                });
                $('.group-filter .btn').eq(0).click();
            }
        });

        //Подсчет суммы столбца
        $.fn.dataTable.Api.register('sum()', function() {
            return this.flatten().reduce(function(a, b) {
                if (typeof a === 'string') {
                    a = $(a).text();
                    a = parseFloat(a.replace(/[^\d.-]/g, ''));
                }
                if (typeof b === 'string') {
                    b = $(b).text();
                    b = parseFloat(b.replace(/[^\d.-]/g, ''));
                }
                return a + b;
            }, 0);
        });

        function dtSummable(table, tr, index) {
            var sum = table.api().column(index, {filter: 'applied'}).data().sum(),
                sumClass = sum < 0 ? 'text-red' : (sum > 0 ? 'text-green' : ''),
                subSums = {},
                title = '';
            table.api().column(index, {filter: 'applied'}).data().each(function(val) {
                var sub = $(val).attr('data-sub');
                if (sub) {
                    $.each(JSON.parse(sub), function(i, s) {
                        if (i in subSums) {
                            subSums[i].sum += s.sum;
                        } else {
                            subSums[i] = s;
                        }
                    });
                }
            });
            $.each(subSums, function(i, s) {
                title += s.name + ': ' + s.sum.toFixed(2) + '&nbsp;руб.<br>'
            });
            $('<span class="' + sumClass + '" data-toggle="tooltip" data-placement="bottom" title="' + title + '">' + sum.toFixed(2) + '&nbsp;руб.</span>').appendTo(tr.find('th').eq(index).empty());
        }
    }

    //Диапазоны дат
    var daterange = $('.date-range');
    if (daterange.length) {
        setDatePicker(daterange);
    }

    //Сумма фиксированной ставки
    var $amount_type = $('[name="amount_type"]');
    if ($amount_type.length) {
        var $amount = $('#amount');
        if ($amount_type.filter(':checked').val() == 'fix')
            $amount.show();
        else
            $amount.hide();
        $amount_type.change(function() {
            if ($(this).val() == 'fix')
                $amount.show();
            else
                $amount.hide().val('');
        });
    }

    //Селекты
    var select = $('.data-select');
    if (select.length) {
        select.each(function(i, el) {
            if ($(el).hasClass('data-select-icons')) {
                $(el).select2({
                    width: "100%",
                    templateSelection: selectWithIcons,
                    templateResult: selectWithIcons,
                    escapeMarkup: function(m) {
                        return m;
                    },
                    matcher: modelMatcher,
                    disabled: $(el).is('[readonly]')
                });
            }
            else {
                $(el).select2({ width: "100%", matcher: modelMatcher, disabled: $(el).is('[readonly]') });
            }
        });
    }

    //Таймлайны
    var timeline = $('.timeline');
    if (timeline.length) {
        if ($('.trashed-filter').length) {
            $('.trashed-filter .btn').click(function () {
                $('.trashed-filter .btn').removeClass('focus');
                $(this).addClass('focus');
                timeline.find('li').show();
                var trashed = $(this).data('trashed');
                if (trashed != 'all') {
                    timeline.find('[data-trashed]:not([data-trashed="' + trashed + '"])').hide();
                    timeline.find('.time-label:not(.time-label-next-action)').each(function (i, val) {
                        if ($(val).nextUntil('.time-label').filter(':visible').length == 0) $(val).hide();
                    });
                }
            });
            $('.trashed-filter .btn').eq(0).click();
        }
    }

    //Подтверждение действия
    $(document).on('click', 'a.are-you-sure', function(e) {
        e.preventDefault();
        var a = $(this),
            target = a.data('target') ? a.data('target') : '#delete',
            n = new Noty({
                killer: true,
                timeout: false,
                text: 'Вы уверены?',
                buttons: [
                    Noty.button('Да', 'btn btn-sm btn-warning', function() {
                        n.close();
                        setTimeout(function() {
                            $(target).attr('action', a.data('action')).submit();
                        }, '150');
                    }),
                    Noty.button('Нет', 'btn btn-sm btn-error', function() {
                        n.close();
                    })
                ]
            }).show();
    });
    $(document).on('click', 'form button.are-you-sure, form [type="submit"].are-you-sure', function(e) {
        e.preventDefault();
        var btn = $(this),
            n = new Noty({
                killer: true,
                timeout: false,
                text: 'Вы уверены?',
                buttons: [
                    Noty.button('Да', 'btn btn-sm btn-warning', function() {
                        n.close();
                        setTimeout(function() {
                            btn.parents('form').submit();
                        }, '150');
                    }),
                    Noty.button('Нет', 'btn btn-sm btn-error', function() {
                        n.close();
                    })
                ]
            }).show();
    });

    //Ajax добавление, редактирование, удаление элементов
    $(document).on('click', 'a.ajax', function(e) {
        e.preventDefault();
        var a = $(this),
            refresh = a.find('.fa-refresh');
        $(a.data('target')).attr('action', a.attr('data-action')).submit();
        if (refresh.length) {
            refresh.addClass('fa-spin');
            setTimeout(function() { refresh.removeClass('fa-spin') }, 30000);
        }
    });
    $(document).on('submit', 'form.ajax', function(e) {
        e.preventDefault();
        var form = $(this),
            fd   = new FormData(form[0]);
        form.find('[type="submit"]').attr('disabled', true).prepend('<i class="fa fa-refresh fa-spin"></i> ');
        $('[form="' + form.attr('id') + '"]').attr('disabled', true).prepend('<i class="fa fa-refresh fa-spin"></i> ');
        $.post({
            url: form.attr('action'),
            data: fd,
            processData: false,
            contentType: false,
            success: function (data) {
                $('.modal').modal('hide');
                form.find('[type="submit"]').attr('disabled', false).find('.fa-refresh').remove();
                $('[form="' + form.attr('id') + '"]').attr('disabled', false).find('.fa-refresh').remove();
                if ((data.ajax && data.ajax.type == 'custom') || data.redirect) {
                    var formGroup = form.find('.form-group');
                    formGroup.removeClass('has-error');
                    formGroup.find('.input-group').removeClass('has-error').removeAttr('title');
                    formGroup.find('.help-block').remove();
                } else {
                    if (!form.hasClass('no-reset'))
                        form.trigger('reset').find('.data-select').trigger('change.select2');
                    $('.fa-refresh').removeClass('fa-spin');
                }

                if (data.redirect) {
                    window.location.href = data.redirect;
                }

                if (data.open) {
                    window.open(data.open);
                }

                if (data.noty) {
                    new Noty({
                        type: data.noty.type,
                        text: data.noty.text
                    }).show();
                }

                if (data.ajax) {
                    if (data.ajax.type == 'create') {
                        var entry  = $(data.ajax.entry),
                            parent = $(data.ajax.parent);
                        parent.prepend(entry);
                        parent.parents('table').DataTable().row.add(entry).draw();
                    }
                    else if (data.ajax.type == 'update') {
                        var prev  = $(data.ajax.entry),
                            entry = $(data.ajax.parent);
                        entry.html(prev.html());
                        $.each(prev.data(), function (i, val) {
                            entry.attr('data-' + i, val);
                        });
                        entry.parents('table').DataTable().row(entry).invalidate().draw(false);
                    }
                    else if (data.ajax.type == 'delete') {
                        var entry = $(data.ajax.parent);
                        entry.remove();
                        entry.parents('table').DataTable().row(entry).remove().draw(false);
                    }
                    else if (data.ajax.type == 'soft-delete') {
                        var entry = $(data.ajax.parent);
                        if (entry.attr('data-trashed') == 0)
                            entry.attr('data-trashed', 1);
                        else
                            entry.attr('data-trashed', 0);
                        if ($('.trashed-filter').length) {
                            $('.trashed-filter .focus').click();
                        }
                    }
                    else if (data.ajax.type == 'custom') {
                        setTimeout(function () {
                            $(data.ajax.parent).html(data.ajax.html);
                            var select = $(data.ajax.parent).find('.data-select');
                            if (select.length) {
                                select.each(function(i, el) {
                                    if ($(el).hasClass('data-select-icons')) {
                                        $(el).select2({
                                            width: "100%",
                                            templateSelection: selectWithIcons,
                                            templateResult: selectWithIcons,
                                            escapeMarkup: function(m) {
                                                return m;
                                            },
                                            matcher: modelMatcher
                                        });
                                    }
                                    else {
                                        $(el).select2({ width: "100%", matcher: modelMatcher });
                                    }
                                });
                            }
                        }, 300);
                    }
                }
            },
            error: function (data) {
                data = data.responseJSON;
                form.find('.form-group').removeClass('has-error').find('.help-block').remove();
                form.find('.input-group').removeClass('has-error').removeAttr('title');
                $('.fa-refresh').removeClass('fa-spin');
                form.find('[type="submit"]').attr('disabled', false).find('.fa-refresh').remove();
                $('[form="' + form.attr('id') + '"]').attr('disabled', false).find('.fa-refresh').remove();
                if (data.errors) {
                    $.each(data.errors, function(key, value) {
                        var nameArr = key.split('.'),
                            name    = '';
                        $.each(nameArr, function(key, value) {
                            if (key == 0) name += value;
                            else if (!$.isNumeric(value)) name += '[' + value + ']';
                        });
                        form.find('[name="' + name + '"], [name="' + name + '[]"]').parents('.form-group').addClass('has-error').append($('<span class="help-block">' + value.join("<br>") + '</span>'));
                        form.find('[name="' + name + '"], [name="' + name + '[]"]').parents('.input-group').addClass('has-error').attr('title', value.join("<br>"));
                    });
                }
                if (data.noty) {
                    new Noty({
                        type: data.noty.type,
                        text: data.noty.text
                    }).show();
                }
            }
        }, 'json');
    });

    //Fix для поиска по optgroup для Select2
    function modelMatcher (params, data) {
        data.parentText = data.parentText || "";

        // Always return the object if there is nothing to compare
        if ($.trim(params.term) === '') {
            return data;
        }

        // Do a recursive check for options with children
        if (data.children && data.children.length > 0) {
            // Clone the data object if there are children
            // This is required as we modify the object to remove any non-matches
            var match = $.extend(true, {}, data);

            // Check each child of the option
            for (var c = data.children.length - 1; c >= 0; c--) {
                var child = data.children[c];
                child.parentText += data.parentText + " " + data.text;

                var matches = modelMatcher(params, child);

                // If there wasn't a match, remove the object in the array
                if (matches == null) {
                    match.children.splice(c, 1);
                }
            }

            // If any children matched, return the new object
            if (match.children.length > 0) {
                return match;
            }

            // If there were no matching children, check just the plain object
            return modelMatcher(params, match);
        }

        // If the typed-in term matches the text of this term, or the text from any
        // parent term, then it's a match.
        var original = (data.parentText + ' ' + data.text).toUpperCase();
        var term = params.term.toUpperCase();


        // Check if the text contains the term
        if (original.indexOf(term) > -1) {
            return data;
        }

        // If it doesn't contain the term, don't return anything
        return null;
    }
});

//Ограниченный ввод только цифр и точки
function numdot(inp) {
    inp.value = inp.value.replace(/[^\d.]*/g, '')
        .replace(/([.])[.]+/g, '$1')
        .replace(/^[^\d]*(\d+([.]\d{0,2})?).*$/g, '$1');
}
$('.numdot').on('input keydown keyup mousedown mouseup select contextmenu drop', function() {
    numdot(this);
});

//Запрет ввода кавычек
function excludeQuotes(inp) {
    inp.value = inp.value.replace(/[\"\']*/g, '');
}
$('.form-control:not([name="phone"]):not([name="client_number"]):not([name$="[phone]"])').on('input keydown keyup mousedown mouseup select contextmenu drop', function() {
    excludeQuotes(this);
});

function tryJsonToArray(str) {
    try {
        return JSON.parse(str);
    } catch (e) {
        return false;
    }
}

function selectWithIcons(option) {
    var original = option.element,
        icons    = $(original).data('icons'),
        style    = $(original).data('style'),
        times    = $(original).data('times'),
        markup   = '';
    if (icons) {
        $.each(icons, function(i, val) {
            markup += '<i class="fa ' + val + '"' + (style ? ' style="' + style + '"' : '') + '></i>';
        });
    }
    if (times) {
        $.each(times, function(i, val) {
            markup += '<span class="badge badge-key"' + (style ? ' style="' + style + '"' : '') + '>' + i + '</span><span class="badge badge-value"' + (style ? ' style="' + style + '"' : '') + '>' + val + '</span>';
        });
    }
    return markup + option.text;
}

function setDatePicker(daterange) {
    daterange.each(function(i, el) {
        var startDate = $(el).data('start-date'),
            endDate = $(el).data('end-date'),
            minDate = $(el).data('min-date'),
            maxDate = $(el).data('max-date'),
            singleDate = $(el).data('single-date'),
            timeDate = $(el).data('time-date'),
            formatDate = $(el).data('format-date'),
            noAUI = $(el).data('no-aui');
        if ($(el).val()) {
            var daterangeVal = $(el).val().split(' - ');
            startDate = daterangeVal[0];
            endDate = daterangeVal[1];
        }
        $(el).daterangepicker({
            'startDate': startDate ? startDate : moment(),
            'endDate': endDate ? endDate : moment(),
            'minDate': minDate ? minDate : false,
            'maxDate': maxDate ? maxDate : false,
            'singleDatePicker': singleDate ? true : false,
            'timePicker': timeDate ? true : false,
            'timePicker24Hour': timeDate ? true : false,
            'autoUpdateInput': noAUI ? false : true,
            'defaultDate': null,
            'locale': {
                'format': formatDate ? formatDate : 'DD.MM.YYYY',
                'separator': ' - ',
                'applyLabel': 'Применить',
                'cancelLabel': 'Отмена',
                'fromLabel': 'С',
                'toLabel': 'По',
                'customRangeLabel': 'По умолчанию',
                'daysOfWeek': [
                    'Вс',
                    'Пн',
                    'Вт',
                    'Ср',
                    'Чт',
                    'Пт',
                    'Сб'
                ],
                'monthNames': [
                    'Январь',
                    'Февраль',
                    'Март',
                    'Апрель',
                    'Май',
                    'Июнь',
                    'Июль',
                    'Август',
                    'Сентябрь',
                    'Октябрь',
                    'Ноябрь',
                    'Декабрь'
                ],
                'firstDay': 1
            }
        }, function(chosen_date) {
            $(el).val(chosen_date.format(formatDate ? formatDate : 'DD.MM.YYYY'));
        });
    });
}

$('.events-menu .btn-box-tool').click(function(e) {
    e.stopPropagation();
    var bh    = $(this).parents('.box-header'),
        label = $(this).parents('.events-menu').find('.label');
    bh.toggleClass('inactive');
    label.text(parseInt(label.text()) + (bh.hasClass('inactive') ? -1 : 1));
    $(this).submit();
});

// Быстрое копирование
$('.fast-copy').on('click', function(e) {
    e.preventDefault();
    if (navigator.clipboard) {
        navigator.clipboard.writeText($(this).text()).then(() => {
            $(this).attr('data-original-title', 'Скопировано').tooltip('show');
        }, () => {
            $(this).attr('data-original-title', 'Ошибка копирования').tooltip('show');
        });
    } else {
        $(this).attr('data-original-title', 'Не поддерживается браузером').tooltip('show');
    }
}).attr('data-original-title', 'Клик для копирования').tooltip().on('hidden.bs.tooltip', function (e) {
    $(e.target).attr('data-original-title', 'Клик для копирования');
});
