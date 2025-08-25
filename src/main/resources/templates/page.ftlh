<#import "layout.ftlh" as layout>

<#macro content styles="" scripts="">
<@layout.body styles scripts>
    <#include "header.ftlh">

    <#include "sidebar.ftlh">

    <!-- Content Wrapper. Contains page content -->
    <div class="content-wrapper">
        <!-- Content Header (Page header) -->
        <section class="content-header">
            <h1>
                ${title ! ""}
                <small>${subtitle ! ""}</small>
            </h1>
        </section>

        <!-- Main content -->
        <section class="content container-fluid">
            <#nested>
        </section>
        <!-- /.content -->
    </div>
    <!-- /.content-wrapper -->

    <#include "footer.ftlh">
</@layout.body>
</#macro>