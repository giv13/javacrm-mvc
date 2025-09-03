<#import "../page.ftlh" as page>
<#import "site.ftlh" as site>
<#import "../util/auth.ftlh" as auth>
<#import "../util/form.ftlh" as form>

<@page.content styles="
    <!-- daterange picker -->
    <link rel=\"stylesheet\" href=\"css/daterangepicker.css\">
    <!-- DataTables -->
    <link rel=\"stylesheet\" href=\"css/dataTables.bootstrap.min.css\">
    <!-- Select2 -->
    <link rel=\"stylesheet\" href=\"css/select2.min.css\">
    <style>
        .domains-row {
            display: none;
        }
        .domains .help-block {
            font-size: 10px;
        }
    </style>
" scripts="
    <!-- date-range-picker -->
    <script src=\"js/moment.min.js\"></script>
    <script src=\"js/daterangepicker.js\"></script>
    <!-- DataTables -->
    <script src=\"js/jquery.dataTables.min.js\"></script>
    <script src=\"js/dataTables.bootstrap.min.js\"></script>
    <!-- Select2 -->
    <script src=\"js/select2/select2.full.min.js\"></script>
    <script src=\"js/select2/i18n/ru.js\"></script>
    <!-- CK Editor -->
    <script src=\"js/ckeditor/ckeditor.js\"></script>
    <script>
        $(document).ready(function() {
            $.each(['create-notes', 'update-notes'], function(i, val) {
                if ($('#' + val).length) CKEDITOR.replace(val);
            });
            for (var i in CKEDITOR.instances) {
                CKEDITOR.instances[i].on('change', function() {
                    CKEDITOR.instances[this.name].updateElement();
                });
            }
            $('#update-notes').change(function() {
                CKEDITOR.instances[$(this).attr('id')].setData($(this).val());
            });

            $('.domains')
                .on('click', '.domains-add', function(e) {
                    e.preventDefault();
                    var tbody = $(this).parents('.domains').find('table tbody');
                    $(tbody)
                        .find('.domains-row')
                        .clone()
                        .removeAttr('class')
                        .appendTo(tbody);
                    contextGroupUserNum(tbody);
                })
                .on('click', '.domains-remove', function(e) {
                    e.preventDefault();
                    var tbody = $(this).parents('.domains').find('table tbody');
                    $(this).parents('tr').remove();
                    contextGroupUserNum(tbody);
                });
            function contextGroupUserNum(tbody) {
                $(tbody).find('tr').each(function(i, val) {
                    if (i) {
                        $i = i;
                        $(val).find('td input').each(function(i, val) {
                            $(val).attr('name', 'domains[' + $i + '][' + $(val).data('name') + ']');
                        });
                    }
                });
                $('[name$=\"[phone]\"]').inputmask('+7 (999) 999-99-99');
                setDatePicker($('[name$=\"[payday]\"]'));
            }
        });
    </script>
">
    <div class="box">
        <@auth.hasPerm perm="SITE_CREATE">
            <div class="box-header with-border">
                <a class="btn btn-success" data-toggle="modal" data-target="#create">Добавить сайт</a>
            </div>
        </@auth.hasPerm>
        <div class="box-body">
            <table id="sites" class="table table-bordered table-striped data-table" data-table-col="1" data-table-dir="asc">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Наименование</th>
                    <th>Логин</th>
                    <th>Пароль</th>
                    <th data-selectable="true">Наш</th>
                    <@auth.hasPerm perm="SITE_UPDATE|SITE_DELETE">
                        <th class="table-control">Упр.</th>
                    </@auth.hasPerm>
                </tr>
                </thead>
                <tbody>
                    <#list sites as row>
                        <@site.row row></@site.row>
                    </#list>
                </tbody>
                <tfoot>
                <tr>
                    <th>ID</th>
                    <th>Наименование</th>
                    <th>Логин</th>
                    <th>Пароль</th>
                    <th>Наш</th>
                    <@auth.hasPerm perm="SITE_UPDATE|SITE_DELETE">
                        <th>Упр.</th>
                    </@auth.hasPerm>
                </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <@form.modals perm="SITE" title="сайта" formAction="sites/create">
        <div class="row">
            <div class="col-xs-12 col-sm-6">
                <@form.input name="name" label="Наименование"/>
            </div>
            <div class="col-xs-12 col-sm-6">
                <@form.input name="link" label="Ссылка в админ-панель"/>
            </div>
            <div class="col-xs-12"></div>
            <div class="col-xs-12 col-sm-6">
                <@form.input name="login" label="Логин"/>
            </div>
            <div class="col-xs-12 col-sm-6">
                <@form.input name="password" label="Пароль"/>
            </div>
        </div>
        <@form.textarea name="notes" label="Записи по сайту"/>
        <@form.radio name="own" label="Наш" inputs={ "false": "Нет", "true": "Да" }/>
    </@form.modals>

    <@form.delete perm="SITE_DELETE"/>
</@page.content>
