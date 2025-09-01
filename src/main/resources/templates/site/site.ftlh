<#macro row site>
<tr data-id="${site.getId()}">
    <td>${site.getId()}</td>
    <td data-search="${site.getName()} | ${site.getLink()}">
        <a href="${site.getLink()}" target="_blank">${site.getName()}</a>
    </td>
    <td>${site.getLogin() ! "&ndash;"}</td>
    <td>${site.getPassword() ! "&ndash;"}</td>
    <td>${site.isOwn() ? then("Да", "Нет")}</td>
    <td><nobr>
        <a href="#" title="Редактировать сайт" data-toggle="modal" data-target="#update" data-action="sites/${site.getId()}" data-record="${site.toJson()}"><i class="fa fa-pencil text-light-blue"></i></a>
        &nbsp;
        <a href="#" title="Удалить сайт" class="are-you-sure" data-action="sites/${site.getId()}"><i class="fa fa-trash-o text-red"></i></a>
    </nobr></td>
</tr>
</#macro>