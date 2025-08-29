<#import "../layout.ftlh" as layout>
<#import "../util/form.ftlh" as form>

<@layout.body class="login-page">
    <div class="login-box">
        <div class="login-logo">
            <a href="/"><b>info</b>CRM</a>
        </div>
        <!-- /.login-logo -->
        <div class="login-box-body">
            <p class="login-box-msg">Войдите, чтобы начать сеанс</p>
            <#if RequestParameters.error??>
                <div class="alert alert-error">
                    Неверное имя пользователя или пароль
                </div>
            </#if>
            <#if RequestParameters.logout??>
                <div class="alert alert-success">
                    Вы успешно вышли из системы
                </div>
            </#if>
            <form action="/auth/login" method="post">
                <@form.csrf/>
                <div class="form-group has-feedback">
                    <input type="email" class="form-control" placeholder="E-mail" name="email">
                    <span class="glyphicon glyphicon-envelope form-control-feedback"></span>
                </div>
                <div class="form-group has-feedback">
                    <input type="password" class="form-control" placeholder="Пароль" name="password">
                    <span class="glyphicon glyphicon-lock form-control-feedback"></span>
                </div>
                <div class="row">
                    <div class="col-xs-8">
                        <div class="checkbox">
                            <label>
                                <input type="checkbox" name="${rememberName}"> Запомнить меня
                            </label>
                        </div>
                    </div>
                    <!-- /.col -->
                    <div class="col-xs-4">
                        <button type="submit" class="btn btn-primary btn-block btn-flat">Войти</button>
                    </div>
                    <!-- /.col -->
                </div>
            </form>

            <a href="#">Забыли пароль?</a>
        </div>
        <!-- /.login-box-body -->
    </div>
    <!-- /.login-box -->
</@layout.body>