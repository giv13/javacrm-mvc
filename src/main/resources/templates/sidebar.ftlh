<!-- Left side column. contains the logo and sidebar -->
<aside class="main-sidebar">

    <!-- sidebar: style can be found in sidebar.less -->
    <section class="sidebar">

        <!-- Sidebar user panel (optional) -->
        <div class="user-panel">
            <div class="pull-left image">
                <img src="img/user2-160x160.jpg" class="img-circle" alt="User Image">
            </div>
            <div class="pull-left info">
                <p>Alexander Pierce</p>
                <!-- Status -->
                <a><i class="fa fa-circle text-success"></i> Online</a>
            </div>
        </div>

        <!-- Sidebar Menu -->
        <ul class="sidebar-menu" data-widget="tree">
            <li class="header">МЕНЮ</li>
            <!-- Optionally, you can add icons to the links -->
            <#list menu as item>
                <li class="
                    <#if item.isActive()>active</#if>
                    <#if item.getSubmenu()?has_content>treeview</#if>
                ">
                    <a href="${item.getUrl()}">
                        <i class="fa fa-${item.getIcon()}"></i> <span>${item.getTitle()}</span>
                        <#if item.getSubmenu()?has_content>
                            <span class="treeview-link" onclick="event.stopPropagation();"></span>
                            <span class="pull-right-container"><i class="fa fa-angle-left"></i></span>
                        </#if>
                    </a>
                    <#if item.getSubmenu()?has_content>
                        <ul class="treeview-menu">
                            <#list item.getSubmenu() as subitem>
                                <li<#if subitem.isActive()> class="active"</#if>>
                                    <a href="${subitem.getUrl()}">
                                        <i class="fa fa-circle-o"></i>
                                        <span>${subitem.getTitle()}</span>
                                    </a>
                                </li>
                            </#list>
                        </ul>
                    </#if>
                </li>
            </#list>
        </ul>
        <!-- /.sidebar-menu -->
    </section>
    <!-- /.sidebar -->
</aside>