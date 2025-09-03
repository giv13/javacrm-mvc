<#macro name>${principal.getName()}</#macro>

<#macro post>${principal.getPost()}</#macro>

<#macro avatar class="img-circle"><img src="${principal.getAvatar() ! "img/user.png"}" class="${class}" alt="<@name/>"></#macro>

<#macro hasPerm perm>
    <#list perm ? split("|") as p>
        <#if permissions ? seq_contains(p) && principal.getAuthorities() ? map(authority -> authority.getAuthority()) ? seq_contains(p)>
            <#nested>
            <#break>
        </#if>
    </#list>
</#macro>