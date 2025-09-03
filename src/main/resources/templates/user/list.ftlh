<#import "../page.ftlh" as page>
<#import "user.ftlh" as user>
<#import "../util/auth.ftlh" as auth>
<#import "../util/form.ftlh" as form>

<@page.content styles="
    <!-- DataTables -->
    <link rel=\"stylesheet\" href=\"css/dataTables.bootstrap.min.css\">
" scripts="
    <!-- DataTables -->
    <script src=\"js/jquery.dataTables.min.js\"></script>
    <script src=\"js/dataTables.bootstrap.min.js\"></script>
">
    <div class="box">
        <@auth.hasPerm perm="USER_CREATE">
            <div class="box-header with-border">
                <a class="btn btn-success" data-toggle="modal" data-target="#create">Добавить сотрудника</a>
            </div>
        </@auth.hasPerm>
        <div class="box-body">
            <table id="users" class="table table-bordered table-striped data-table" data-table-col="1" data-table-dir="asc">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Имя</th>
                    <th>Должность</th>
                    <th>E-mail</th>
                    <th>Роли</th>
                    <@auth.hasPerm perm="USER_UPDATE|USER_DELETE">
                        <th class="table-control">Упр.</th>
                    </@auth.hasPerm>
                </tr>
                </thead>
                <tbody>
                    <#list users as row>
                        <@user.row row></@user.row>
                    </#list>
                </tbody>
                <tfoot>
                <tr>
                    <th>ID</th>
                    <th>Имя</th>
                    <th>Должность</th>
                    <th>E-mail</th>
                    <th>Роли</th>
                    <@auth.hasPerm perm="USER_UPDATE|USER_DELETE">
                        <th>Упр.</th>
                    </@auth.hasPerm>
                </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <@form.modals perm="USER" title="сотрудника" formAction="users/create">
        <@form.input name="name" label="Имя"/>
        <@form.input name="post" label="Должность"/>
        <@form.input name="email" label="E-mail"/>
        <div class="row">
            <div class="col-xs-12 col-sm-6">
                <@form.input name="password" label="Пароль"/>
            </div>
            <div class="col-xs-12 col-sm-6">
                <@form.input name="passwordConfirmation" label="Повторите пароль"/>
            </div>
        </div>
        <@form.checkbox name="roles" label="Роли" inputs=roles/>
    </@form.modals>

    <@form.delete perm="USER_DELETE"/>
</@page.content>
