<#macro row user>
<tr data-id="${user.getId()}">
    <td>${user.getId()}</td>
    <td><img src="${user.getAvatar() ! "img/user.png"}" width="25" class="img-circle">&ensp;${user.getName()}</td>
    <td>${user.getPost()}</td>
    <td>${user.getEmail()}</td>
    <td>${user.getRoles() ? map(role -> role.getDisplayName()) ? join(", ")}</td>
    <td><nobr>
        <a href="#" title="Редактировать сотрудника" data-toggle="modal" data-target="#update" data-action="users/${user.getId()}" data-record="${user.toJson()}"><i class="fa fa-pencil text-light-blue"></i></a>
        &nbsp;
        <a href="#" title="Удалить сотрудника" class="are-you-sure" data-action="users/${user.getId()}"><i class="fa fa-trash-o text-red"></i></a>
    </nobr></td>
</tr>
</#macro>