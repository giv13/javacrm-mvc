<#import "util/auth.ftlh" as auth>

<!-- Left side column. contains the logo and sidebar -->
<aside class="main-sidebar">

    <!-- sidebar: style can be found in sidebar.less -->
    <section class="sidebar">

        <!-- Sidebar user panel (optional) -->
        <div class="user-panel">
            <div class="pull-left image">
                <@auth.avatar/>
            </div>
            <div class="pull-left info">
                <p><@auth.name/></p>
                <!-- Status -->
                <a><i class="fa fa-circle text-success"></i> Online</a>
            </div>
        </div>

        <!-- Sidebar Menu -->
        <ul class="sidebar-menu" data-widget="tree">
            <li class="header">МЕНЮ</li>
            <!-- Optionally, you can add icons to the links -->
            <#list menu as item>
                <#if item.isVisible()>
                    <#assign hasSubmenu = item.getSubmenu() ? has_content && ((item.getSubmenu() ? filter(subitem -> subitem.isVisible()) ? size) > 0)>
                    <li class="
                        <#if item.isActive()>active</#if>
                        <#if hasSubmenu>treeview</#if>
                    ">
                        <a href="${item.getUrl()}">
                            <i class="fa fa-${item.getIcon()}"></i> <span>${item.getTitle()}</span>
                            <#if hasSubmenu>
                                <span class="treeview-link" onclick="event.stopPropagation();"></span>
                                <span class="pull-right-container"><i class="fa fa-angle-left"></i></span>
                            </#if>
                        </a>
                        <#if hasSubmenu>
                            <ul class="treeview-menu">
                                <#list item.getSubmenu() as subitem>
                                    <#if subitem.isVisible()>
                                        <li<#if subitem.isActive()> class="active"</#if>>
                                            <a href="${subitem.getUrl()}">
                                                <i class="fa fa-circle-o"></i>
                                                <span>${subitem.getTitle()}</span>
                                            </a>
                                        </li>
                                    </#if>
                                </#list>
                            </ul>
                        </#if>
                    </li>
                </#if>
            </#list>
        </ul>
        <!-- /.sidebar-menu -->
    </section>
    <!-- /.sidebar -->
</aside>