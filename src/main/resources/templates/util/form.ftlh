<#import "../util/auth.ftlh" as auth>

<#macro csrf>
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
</#macro>

<#macro modal id title formMethod="post" formAction="/" okBtnClass="default" okBtnText="OK">
    <#assign modalId = id>
    <div class="modal fade" id="${id}">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <button type="button" class="close" data-dismiss="modal">×</button>
                    <h4 class="modal-title">${title}</h4>
                </div>
                <div class="modal-body">
                    <form method="${(formMethod == "get") ? then("get", "post")}" action="${formAction}" id="${id}-form" class="ajax">
                        <#if formMethod != "get" && formMethod != "post">
                            <input type="hidden" name="_method" value="${formMethod?upper_case}">
                        </#if>
                        <@csrf/>
                        <#nested>
                    </form>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-default pull-left" data-dismiss="modal">Отмена</button>
                    <button type="submit" form="${id}-form" class="btn btn-${okBtnClass}">${okBtnText}</button>
                </div>
            </div>
        </div>
    </div>
</#macro>

<#macro create perm id="create" title="Добавление записи" formMethod="post" formAction="/" okBtnClass="success" okBtnText="Добавить">
    <@auth.hasPerm perm=perm>
        <@modal id=id title=title formMethod=formMethod formAction=formAction okBtnClass=okBtnClass okBtnText=okBtnText>
            <#nested>
        </@modal>
    </@auth.hasPerm>
</#macro>

<#macro update perm id="update" title="Обновление записи" formMethod="put" formAction="/" okBtnClass="primary" okBtnText="Обновить">
    <@auth.hasPerm perm=perm>
        <@modal id=id title=title formMethod=formMethod formAction=formAction okBtnClass=okBtnClass okBtnText=okBtnText>
            <#nested>
        </@modal>
    </@auth.hasPerm>
</#macro>

<#macro modals perm title="записи" formAction="/">
    <@create perm=perm + "_CREATE" title="Добавление " + title formAction=formAction><#nested></@create>
    <@update perm=perm + "_UPDATE" title="Обновление " + title><#nested></@update>
</#macro>

<#macro delete perm>
    <@auth.hasPerm perm=perm>
        <form method="post" action="/" id="delete" class="ajax">
            <input type="hidden" name="_method" value="DELETE">
            <@csrf/>
        </form>
    </@auth.hasPerm>
</#macro>

<#macro input name prefix=modalId ! "" type="text" label="" placeholder="">
    <div class="form-group">
        <#if label??>
            <label for="<#if prefix?has_content>${prefix}-</#if>${name}">${label}</label>
        </#if>
        <input id="<#if prefix?has_content>${prefix}-</#if>${name}" class="form-control" placeholder="${placeholder ! label}" name="${name}" type="${type}">
    </div>
</#macro>

<#macro textarea name prefix=modalId ! "" label="" placeholder="">
    <div class="form-group">
        <#if label??>
            <label for="<#if prefix?has_content>${prefix}-</#if>${name}">${label}</label>
        </#if>
        <textarea id="<#if prefix?has_content>${prefix}-</#if>${name}" class="form-control" placeholder="${placeholder ! label}" name="${name}" cols="50" rows="10"></textarea>
    </div>
</#macro>

<#macro radio name label inputs>
    <div class="form-group">
        <label>${label}</label>
        <#list inputs as value, label>
            <div class="radio">
                <label>
                    <input type="radio" name="${name}" value="${value}"<#if label?index == 0> checked</#if>> ${label}
                </label>
            </div>
        </#list>
    </div>
</#macro>

<#macro checkbox name label inputs>
    <div class="form-group">
        <label>${label}</label>
        <#list inputs as value, label>
            <div class="checkbox">
                <label>
                    <input type="checkbox" name="${name}[]" value="${value}"> ${label}
                </label>
            </div>
        </#list>
    </div>
</#macro>