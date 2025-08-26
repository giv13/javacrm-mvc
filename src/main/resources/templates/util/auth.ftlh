<#macro name>${auth.getName() ! auth.getEmail()}</#macro>

<#macro post>${auth.getPost()}</#macro>

<#macro avatar class="img-circle"><img src="${auth.getAvatar() ! "img/user.png"}" class="${class}" alt="<@name/>"></#macro>