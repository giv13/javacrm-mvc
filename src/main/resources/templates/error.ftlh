<#import "page.ftlh" as page>

<@page.content withTitle=false>
    <div class="error-page">
        <h2 class="headline text-${color ! "red"}"> ${code ! "500"}</h2>
        <div class="error-content">
            <h3><i class="fa fa-warning text-${color ! "red"}"></i> Упс! ${title ! "Что-то пошло не так"}</h3>
            <p>${message ! "Возникла непредвиденная ошибка."} Вернуться <a href="/">на главную</a>.</p>
        </div>
    </div>
</@page.content>