<#import "/spring.ftl" as spring>

<#macro csrf>
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
</#macro>

<#macro create id="create" title="Добавление записи" action="/" btn="Сохранить">
    <div class="modal fade" id="${id}">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <button type="button" class="close" data-dismiss="modal">×</button>
                    <h4 class="modal-title">${title}</h4>
                </div>
                <div class="modal-body">
                    <form method="post" action="${action}" id="${id}-form" class="ajax">
                        <@csrf/>
                        <#nested>
                    </form>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-default pull-left" data-dismiss="modal">Отмена</button>
                    <button type="submit" form="${id}-form" class="btn btn-success">${btn}</button>
                </div>
            </div>
        </div>
    </div>
</#macro>

<#macro input path prefix="create" type="text" label="" placeholder="">
    <@spring.bind path/>
    <div class="form-group">
        <#if label??>
            <label for="${prefix}-${spring.status.expression}">${label}</label>
        </#if>
        <input id="${prefix}-${spring.status.expression}" class="form-control" placeholder="${placeholder ! label}" name="${spring.status.expression}" type="${type}">
    </div>
</#macro>

<#macro textarea path prefix="create" label="" placeholder="">
    <@spring.bind path/>
    <div class="form-group">
        <#if label??>
            <label for="${prefix}-${spring.status.expression}">${label}</label>
        </#if>
        <textarea id="${prefix}-${spring.status.expression}" class="form-control" placeholder="${placeholder ! label}" name="${spring.status.expression}" cols="50" rows="10"></textarea>
    </div>
</#macro>

<#macro radio path label inputs>
    <@spring.bind path/>
    <div class="form-group">
        <label>${label}</label>
        <#list inputs as value, label>
            <div class="radio">
                <label>
                    <input type="radio" name="${spring.status.expression}" value="${value}"<#if label?index == 0> checked</#if>> ${label}
                </label>
            </div>
        </#list>
    </div>
</#macro>